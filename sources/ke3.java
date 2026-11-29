// default package

import android.os.Build;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ke3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x01bc, code lost:
    
        r9 = org.telegram.ui.Dictation.DictationAsr.nativeFileNext(r3);
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ira iraVar;
        f84 f84Var;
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
                ue3 ue3Var = (ue3) obj;
                if (!ue3Var.g.A0 || Build.VERSION.SDK_INT < 32 || (iraVar = ue3Var.i) == null || !iraVar.b || (f84Var = ue3Var.a) == null) {
                    return;
                }
                f84Var.h.c(10, null).b();
                return;
            case 1:
                ((ze3) obj).i.v();
                return;
            case 2:
                my0[] my0VarArr = (my0[]) obj;
                my0 my0Var = my0VarArr[0];
                if (my0Var != null) {
                    my0Var.dismiss();
                    my0VarArr[0] = null;
                    return;
                }
                return;
            case 3:
                sr3 q = sr3.q(((k5) obj).a);
                q.getMessagesStorage().a.c(new or3(q, objArr == true ? 1 : 0));
                return;
            case 4:
                ((am3) obj).updateColors();
                return;
            case 5:
                ((zbc) obj).updateColors();
                return;
            case 6:
                ((l9) obj).updateColors();
                return;
            case 7:
                ((bl3) ((qh2) obj).b).g0.setAlpha(1.0f);
                return;
            case 8:
                Bundle bundle = new Bundle();
                bl3 bl3Var = ((lk3) obj).a;
                i = ((e) bl3Var).currentAccount;
                bundle.putLong("user_id", aec.h(i).e());
                bundle.putBoolean("my_profile", true);
                bl3Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                bl3 bl3Var2 = ((ok3) obj).I0;
                bl3Var2.showDialog(new jn8((e) bl3Var2, 9, true));
                bl3Var2.A0.setIsEditing(false);
                bl3Var2.d5(false);
                return;
            case 10:
                bl3 bl3Var3 = ((rk3) obj).b;
                bl3Var3.A0.setIsEditing(true);
                bl3Var3.d5(true);
                return;
            case 11:
                cl3 cl3Var = (cl3) obj;
                cl3Var.a.a(!r1.f, true);
                hm.d3(cl3Var.f, 3000L);
                return;
            case 12:
                ((c0a) obj).W(false);
                return;
            case 13:
                a0a a0aVar = (a0a) obj;
                uh4 uh4Var = a0aVar.B0;
                if (uh4Var != null) {
                    ((gi3) uh4Var).g(false, null, a0aVar.z0, a0aVar.A0);
                    return;
                }
                return;
            case 14:
                an3 an3Var = (an3) obj;
                an3Var.c = xm3.d;
                an3Var.J.clear();
                int i2 = an3Var.G0;
                if (i2 >= 0 && i2 < an3Var.b()) {
                    an3Var.g(an3Var.G0);
                }
                an3Var.P();
                return;
            case 15:
                gn3 gn3Var = ((en3) obj).d;
                gn3Var.s = false;
                gn3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(gn3Var);
                gn3Var.G = 0L;
                cvc cvcVar = (cvc) gn3Var;
                evc evcVar = cvcVar.M;
                if (evcVar.d == cvcVar) {
                    evcVar.h();
                    return;
                }
                return;
            case 16:
                ((in3) obj).c(null, null);
                return;
            case 17:
                xn3 xn3Var = (xn3) obj;
                long h = DictationAsr.h(xn3Var.b);
                if (h == 0) {
                    xn3Var.b(xn3Var.o);
                    return;
                }
                DictationAsr.Q();
                zn3 zn3Var = xn3Var.a;
                synchronized (zn3Var.a) {
                    z = zn3Var.d;
                }
                if (!z) {
                    String a = xn3Var.b.a(xn3Var.c);
                    String str = a.split(",")[0];
                    nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, rha.o() == 0 ? 2 : 4);
                    StringBuilder sb = new StringBuilder("tinyasr: session ");
                    ow6.u(sb, xn3Var.b.a, " in ", a, " (from ");
                    sb.append(str);
                    sb.append("), audio from 0 ms");
                    Log.d("Dictation", sb.toString());
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i3 = 0;
                    while (true) {
                        try {
                            if (!xn3Var.l) {
                                boolean z2 = xn3Var.k;
                                int c = xn3Var.a.c() - i3;
                                if (c >= 2) {
                                    int min = Math.min(10240, c & (-2)) + i3;
                                    byte[] b2 = xn3Var.a.b(i3, min);
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                    nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b2, 0, b2.length);
                                    xn3Var.a(nativeSessionPush);
                                    j += SystemClock.elapsedRealtime() - elapsedRealtime2;
                                    xn3Var.m = min;
                                    i3 = min;
                                } else if (z2) {
                                    nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                    xn3Var.a(nativeSessionFinish);
                                    Log.d("Dictation", "tinyasr: finished, " + (i3 / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                } else {
                                    Thread.sleep(40L);
                                }
                            }
                        } catch (InterruptedException unused) {
                        } catch (Throwable th) {
                            DictationAsr.nativeSessionFree(nativeSessionNew);
                            DictationAsr.U(xn3Var.b);
                            throw th;
                        }
                    }
                    DictationAsr.nativeSessionFree(nativeSessionNew);
                    DictationAsr.U(xn3Var.b);
                    xn3Var.b(xn3Var.o);
                    return;
                }
                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                zn3 zn3Var2 = xn3Var.a;
                byte[] b3 = zn3Var2.b(0, zn3Var2.c());
                xn3Var.m = b3.length;
                int length = b3.length / 2;
                float[] fArr = new float[length];
                for (int i4 = 0; i4 < length; i4++) {
                    int i5 = i4 << 1;
                    fArr[i4] = ((short) ((b3[i5] & 255) | (b3[i5 + 1] << 8))) / 32768.0f;
                }
                nativeFileNew = DictationAsr.nativeFileNew(h, fArr, xn3Var.b.a(xn3Var.c), rha.o() == 0 ? 2 : 4);
                try {
                    if (nativeFileNew == 0) {
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.U(xn3Var.b);
                        while (!xn3Var.k && !xn3Var.l) {
                            Thread.sleep(10L);
                        }
                    } else {
                        while (!xn3Var.l && nativeFileNext != null) {
                            try {
                                try {
                                    DictationAsr.m(xn3Var.e, new JSONArray(nativeFileNext), null);
                                } catch (Exception e) {
                                    Log.e("Dictation", "tinyasr: words " + nativeFileNext, e);
                                }
                                xn3Var.b(null);
                            } catch (Throwable th2) {
                                if (nativeFileNew != 0) {
                                    DictationAsr.nativeFileFree(nativeFileNew);
                                }
                                DictationAsr.U(xn3Var.b);
                                while (!xn3Var.k && !xn3Var.l) {
                                    try {
                                        Thread.sleep(10L);
                                    } catch (InterruptedException unused2) {
                                    }
                                }
                                xn3Var.b(xn3Var.o);
                                throw th2;
                            }
                        }
                        Log.d("Dictation", "tinyasr: file pass in " + xn3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime3) + " ms");
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.U(xn3Var.b);
                        while (!xn3Var.k && !xn3Var.l) {
                            Thread.sleep(10L);
                        }
                    }
                } catch (InterruptedException unused3) {
                }
                xn3Var.b(xn3Var.o);
                return;
            case 18:
                hm.E3((ty1) obj);
                return;
            case 19:
                ((cs3) obj).a(false);
                return;
            case 20:
                ((qu3) obj).a();
                return;
            case 21:
                hm.t1(((n7a) obj).b.getEditText());
                return;
            case 22:
                ((xv3) obj).removeSelfFromStack();
                return;
            case 23:
                ((EglBase10Impl.EglConnection) obj).lambda$new$0();
                return;
            case 24:
                ((EglBase14Impl.EglConnection) obj).lambda$new$0();
                return;
            case 25:
                ((EglRenderer) obj).renderFrameOnRenderThread();
                return;
            case 26:
                ((EglBase.EglConnection) obj).release();
                return;
            case 27:
                m11.u(((nw3) ((sv) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 28:
                nw3 nw3Var = ((mw3) obj).a;
                nw3Var.r1.setVisibility(4);
                nw3Var.q1.setVisibility(4);
                ImageView imageView = nw3Var.w1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            default:
                yw3 yw3Var = (yw3) obj;
                ArrayList arrayList = yw3Var.y;
                ArrayList arrayList2 = yw3Var.x;
                if (yw3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = yw3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = yw3Var.w;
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
                        long j2 = yw3Var.K;
                        if (j2 != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j2;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = ye7.t1(yw3Var.b).k1(yw3Var.J);
                        ConnectionsManager.getInstance(yw3Var.b).sendRequest(tL_messages_setTyping, null);
                        yw3Var.r = 0;
                        yw3Var.w = null;
                        yw3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                    } catch (JSONException e2) {
                        yw3Var.r = 0;
                        yw3Var.w = null;
                        yw3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                        fd4.g(e2, true);
                    }
                }
                yw3Var.E = null;
                return;
        }
    }
}
