// default package

import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import android.widget.ImageView;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ProfileActivity;
import org.webrtc.EglBase;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lh3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x01de, code lost:
    
        r8 = org.telegram.ui.Dictation.DictationAsr.nativeFileNext(r2);
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        long nativeSessionNew;
        String nativeSessionPush;
        String nativeSessionFinish;
        long nativeFileNew;
        String nativeFileNext;
        byte b = this.a;
        long j = 0;
        Object[] objArr = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                nx0[] nx0VarArr = (nx0[]) obj;
                nx0 nx0Var = nx0VarArr[0];
                if (nx0Var != null) {
                    nx0Var.dismiss();
                    nx0VarArr[0] = null;
                    return;
                }
                return;
            case 1:
                yq3 q = yq3.q(((k5) obj).a);
                q.getMessagesStorage().a.c(new uq3(q, objArr == true ? 1 : 0));
                return;
            case 2:
                ((fl3) obj).updateColors();
                return;
            case 3:
                ((vcc) obj).updateColors();
                return;
            case 4:
                ((l9) obj).updateColors();
                return;
            case 5:
                ((gk3) ((ug2) obj).b).g0.setAlpha(1.0f);
                return;
            case 6:
                Bundle bundle = new Bundle();
                gk3 gk3Var = ((qj3) obj).a;
                i = ((e) gk3Var).currentAccount;
                bundle.putLong("user_id", wec.h(i).e());
                bundle.putBoolean("my_profile", true);
                gk3Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 7:
                gk3 gk3Var2 = ((tj3) obj).I0;
                gk3Var2.showDialog(new io8((e) gk3Var2, 9, true));
                gk3Var2.A0.setIsEditing(false);
                gk3Var2.c5(false);
                return;
            case 8:
                gk3 gk3Var3 = ((wj3) obj).b;
                gk3Var3.A0.setIsEditing(true);
                gk3Var3.c5(true);
                return;
            case 9:
                hk3 hk3Var = (hk3) obj;
                hk3Var.a.a(!r1.f, true);
                hl.e3(hk3Var.f, 3000L);
                return;
            case 10:
                ((b1a) obj).W(false);
                return;
            case 11:
                z0a z0aVar = (z0a) obj;
                rh4 rh4Var = z0aVar.B0;
                if (rh4Var != null) {
                    ((jh3) rh4Var).i(false, null, z0aVar.z0, z0aVar.A0);
                    return;
                }
                return;
            case 12:
                fm3 fm3Var = (fm3) obj;
                fm3Var.c = cm3.d;
                fm3Var.J.clear();
                int i2 = fm3Var.G0;
                if (i2 >= 0 && i2 < fm3Var.b()) {
                    fm3Var.g(fm3Var.G0);
                }
                fm3Var.P();
                return;
            case 13:
                lm3 lm3Var = ((jm3) obj).d;
                lm3Var.s = false;
                lm3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(lm3Var);
                lm3Var.G = 0L;
                dwc dwcVar = (dwc) lm3Var;
                ewc ewcVar = dwcVar.M;
                if (ewcVar.d == dwcVar) {
                    ewcVar.h();
                    return;
                }
                return;
            case 14:
                ((nm3) obj).c(null, null);
                return;
            case 15:
                dn3 dn3Var = (dn3) obj;
                long h = DictationAsr.h(dn3Var.b);
                if (h == 0) {
                    dn3Var.b(dn3Var.o);
                    return;
                }
                DictationAsr.R();
                fn3 fn3Var = dn3Var.a;
                synchronized (fn3Var.a) {
                    z = fn3Var.d;
                }
                if (!z) {
                    String a = dn3Var.b.a(dn3Var.c);
                    String str = a.split(",")[0];
                    nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, qia.o() == 0 ? 2 : 4);
                    StringBuilder sb = new StringBuilder("tinyasr: session ");
                    uv6.v(sb, dn3Var.b.a, " in ", a, " (from ");
                    sb.append(str);
                    sb.append("), audio from 0 ms");
                    Log.d("Dictation", sb.toString());
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i3 = 0;
                    while (true) {
                        try {
                            if (!dn3Var.l) {
                                boolean z2 = dn3Var.k;
                                int c = dn3Var.a.c() - i3;
                                if (c >= 2) {
                                    int min = Math.min(10240, c & (-2)) + i3;
                                    byte[] b2 = dn3Var.a.b(i3, min);
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                    nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b2, 0, b2.length);
                                    dn3Var.a(nativeSessionPush);
                                    j += SystemClock.elapsedRealtime() - elapsedRealtime2;
                                    dn3Var.m = min;
                                    i3 = min;
                                } else if (z2) {
                                    nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                    dn3Var.a(nativeSessionFinish);
                                    Log.d("Dictation", "tinyasr: finished, " + (i3 / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                } else {
                                    Thread.sleep(40L);
                                }
                            }
                        } catch (InterruptedException unused) {
                        } catch (Throwable th) {
                            DictationAsr.nativeSessionFree(nativeSessionNew);
                            DictationAsr.V(dn3Var.b);
                            throw th;
                        }
                    }
                    DictationAsr.nativeSessionFree(nativeSessionNew);
                    DictationAsr.V(dn3Var.b);
                    dn3Var.b(dn3Var.o);
                    return;
                }
                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                fn3 fn3Var2 = dn3Var.a;
                byte[] b3 = fn3Var2.b(0, fn3Var2.c());
                dn3Var.m = b3.length;
                int length = b3.length / 2;
                float[] fArr = new float[length];
                for (int i4 = 0; i4 < length; i4++) {
                    int i5 = i4 << 1;
                    fArr[i4] = ((short) ((b3[i5] & 255) | (b3[i5 + 1] << 8))) / 32768.0f;
                }
                nativeFileNew = DictationAsr.nativeFileNew(h, fArr, dn3Var.b.a(dn3Var.c), qia.o() == 0 ? 2 : 4);
                try {
                    if (nativeFileNew == 0) {
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.V(dn3Var.b);
                        while (!dn3Var.k && !dn3Var.l) {
                            Thread.sleep(10L);
                        }
                    } else {
                        while (!dn3Var.l && nativeFileNext != null) {
                            try {
                                try {
                                    DictationAsr.m(dn3Var.e, new JSONArray(nativeFileNext), null);
                                } catch (Exception e) {
                                    Log.e("Dictation", "tinyasr: words " + nativeFileNext, e);
                                }
                                dn3Var.b(null);
                            } catch (Throwable th2) {
                                if (nativeFileNew != 0) {
                                    DictationAsr.nativeFileFree(nativeFileNew);
                                }
                                DictationAsr.V(dn3Var.b);
                                while (!dn3Var.k && !dn3Var.l) {
                                    try {
                                        Thread.sleep(10L);
                                    } catch (InterruptedException unused2) {
                                    }
                                }
                                dn3Var.b(dn3Var.o);
                                throw th2;
                            }
                        }
                        Log.d("Dictation", "tinyasr: file pass in " + dn3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime3) + " ms");
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.V(dn3Var.b);
                        while (!dn3Var.k && !dn3Var.l) {
                            Thread.sleep(10L);
                        }
                    }
                } catch (InterruptedException unused3) {
                }
                dn3Var.b(dn3Var.o);
                return;
            case 16:
                hl.F3((wx1) obj);
                return;
            case 17:
                ((ir3) obj).a(false);
                return;
            case 18:
                ((vt3) obj).a();
                return;
            case 19:
                hl.u1(((n8a) obj).b.getEditText());
                return;
            case 20:
                ((ev3) obj).removeSelfFromStack();
                return;
            case 21:
                ((EglBase10Impl.EglConnection) obj).lambda$new$0();
                return;
            case 22:
                ((EglBase14Impl.EglConnection) obj).lambda$new$0();
                return;
            case 23:
                ((EglRenderer) obj).renderFrameOnRenderThread();
                return;
            case 24:
                ((EglBase.EglConnection) obj).release();
                return;
            case 25:
                n01.u(((uv3) ((su) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 26:
                uv3 uv3Var = ((tv3) obj).a;
                uv3Var.r1.setVisibility(4);
                uv3Var.q1.setVisibility(4);
                ImageView imageView = uv3Var.w1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            case 27:
                fw3 fw3Var = (fw3) obj;
                ArrayList arrayList = fw3Var.y;
                ArrayList arrayList2 = fw3Var.x;
                if (fw3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = fw3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = fw3Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new TLRPC.TL_dataJSON();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList.get(i6)).intValue() + 1);
                            jSONObject2.put("t", ((Long) arrayList2.get(i6)).longValue() / 1000.0f);
                            jSONArray.put(i6, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tL_sendMessageEmojiInteraction.interaction.data = jSONObject.toString();
                        TLRPC.TL_messages_setTyping tL_messages_setTyping = new TLRPC.TL_messages_setTyping();
                        long j2 = fw3Var.K;
                        if (j2 != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j2;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = ef7.s1(fw3Var.b).j1(fw3Var.J);
                        ConnectionsManager.getInstance(fw3Var.b).sendRequest(tL_messages_setTyping, null);
                        fw3Var.r = 0;
                        fw3Var.w = null;
                        fw3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                    } catch (JSONException e2) {
                        fw3Var.r = 0;
                        fw3Var.w = null;
                        fw3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                        ed4.g(e2, true);
                    }
                }
                fw3Var.E = null;
                return;
            case 28:
                w21.e();
                io8 io8Var = new io8((e) new qu0((wz7) obj), 14, false);
                io8Var.setOnDismissListener(new h5((byte) 6));
                io8Var.show();
                return;
            default:
                ((rw3) obj).F();
                return;
        }
    }
}
