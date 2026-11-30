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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ih3(Object obj, byte b) {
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
                vq3 q = vq3.q(((k5) obj).a);
                q.getMessagesStorage().a.c(new rq3(q, objArr == true ? 1 : 0));
                return;
            case 2:
                ((dl3) obj).updateColors();
                return;
            case 3:
                ((obc) obj).updateColors();
                return;
            case 4:
                ((l9) obj).updateColors();
                return;
            case 5:
                ((dk3) ((tg2) obj).b).g0.setAlpha(1.0f);
                return;
            case 6:
                Bundle bundle = new Bundle();
                dk3 dk3Var = ((oj3) obj).a;
                i = ((e) dk3Var).currentAccount;
                bundle.putLong("user_id", pdc.h(i).e());
                bundle.putBoolean("my_profile", true);
                dk3Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 7:
                dk3 dk3Var2 = ((rj3) obj).I0;
                dk3Var2.showDialog(new an8((e) dk3Var2, 9, true));
                dk3Var2.A0.setIsEditing(false);
                dk3Var2.c5(false);
                return;
            case 8:
                dk3 dk3Var3 = ((uj3) obj).b;
                dk3Var3.A0.setIsEditing(true);
                dk3Var3.c5(true);
                return;
            case 9:
                ek3 ek3Var = (ek3) obj;
                ek3Var.a.a(!r1.f, true);
                gl.e3(ek3Var.f, 3000L);
                return;
            case 10:
                ((uz9) obj).W(false);
                return;
            case 11:
                sz9 sz9Var = (sz9) obj;
                lh4 lh4Var = sz9Var.B0;
                if (lh4Var != null) {
                    ((gh3) lh4Var).i(false, null, sz9Var.z0, sz9Var.A0);
                    return;
                }
                return;
            case 12:
                dm3 dm3Var = (dm3) obj;
                dm3Var.c = am3.d;
                dm3Var.J.clear();
                int i2 = dm3Var.G0;
                if (i2 >= 0 && i2 < dm3Var.b()) {
                    dm3Var.g(dm3Var.G0);
                }
                dm3Var.P();
                return;
            case 13:
                jm3 jm3Var = ((hm3) obj).d;
                jm3Var.s = false;
                jm3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(jm3Var);
                jm3Var.G = 0L;
                tuc tucVar = (tuc) jm3Var;
                uuc uucVar = tucVar.M;
                if (uucVar.d == tucVar) {
                    uucVar.h();
                    return;
                }
                return;
            case 14:
                ((lm3) obj).c(null, null);
                return;
            case 15:
                an3 an3Var = (an3) obj;
                long h = DictationAsr.h(an3Var.b);
                if (h == 0) {
                    an3Var.b(an3Var.o);
                    return;
                }
                DictationAsr.Q();
                cn3 cn3Var = an3Var.a;
                synchronized (cn3Var.a) {
                    z = cn3Var.d;
                }
                if (!z) {
                    String a = an3Var.b.a(an3Var.c);
                    String str = a.split(",")[0];
                    nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, kha.o() == 0 ? 2 : 4);
                    StringBuilder sb = new StringBuilder("tinyasr: session ");
                    uv6.u(sb, an3Var.b.a, " in ", a, " (from ");
                    sb.append(str);
                    sb.append("), audio from 0 ms");
                    Log.d("Dictation", sb.toString());
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i3 = 0;
                    while (true) {
                        try {
                            if (!an3Var.l) {
                                boolean z2 = an3Var.k;
                                int c = an3Var.a.c() - i3;
                                if (c >= 2) {
                                    int min = Math.min(10240, c & (-2)) + i3;
                                    byte[] b2 = an3Var.a.b(i3, min);
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                    nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b2, 0, b2.length);
                                    an3Var.a(nativeSessionPush);
                                    j += SystemClock.elapsedRealtime() - elapsedRealtime2;
                                    an3Var.m = min;
                                    i3 = min;
                                } else if (z2) {
                                    nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                    an3Var.a(nativeSessionFinish);
                                    Log.d("Dictation", "tinyasr: finished, " + (i3 / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                } else {
                                    Thread.sleep(40L);
                                }
                            }
                        } catch (InterruptedException unused) {
                        } catch (Throwable th) {
                            DictationAsr.nativeSessionFree(nativeSessionNew);
                            DictationAsr.U(an3Var.b);
                            throw th;
                        }
                    }
                    DictationAsr.nativeSessionFree(nativeSessionNew);
                    DictationAsr.U(an3Var.b);
                    an3Var.b(an3Var.o);
                    return;
                }
                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                cn3 cn3Var2 = an3Var.a;
                byte[] b3 = cn3Var2.b(0, cn3Var2.c());
                an3Var.m = b3.length;
                int length = b3.length / 2;
                float[] fArr = new float[length];
                for (int i4 = 0; i4 < length; i4++) {
                    int i5 = i4 << 1;
                    fArr[i4] = ((short) ((b3[i5] & 255) | (b3[i5 + 1] << 8))) / 32768.0f;
                }
                nativeFileNew = DictationAsr.nativeFileNew(h, fArr, an3Var.b.a(an3Var.c), kha.o() == 0 ? 2 : 4);
                try {
                    if (nativeFileNew == 0) {
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.U(an3Var.b);
                        while (!an3Var.k && !an3Var.l) {
                            Thread.sleep(10L);
                        }
                    } else {
                        while (!an3Var.l && nativeFileNext != null) {
                            try {
                                try {
                                    DictationAsr.m(an3Var.e, new JSONArray(nativeFileNext), null);
                                } catch (Exception e) {
                                    Log.e("Dictation", "tinyasr: words " + nativeFileNext, e);
                                }
                                an3Var.b(null);
                            } catch (Throwable th2) {
                                if (nativeFileNew != 0) {
                                    DictationAsr.nativeFileFree(nativeFileNew);
                                }
                                DictationAsr.U(an3Var.b);
                                while (!an3Var.k && !an3Var.l) {
                                    try {
                                        Thread.sleep(10L);
                                    } catch (InterruptedException unused2) {
                                    }
                                }
                                an3Var.b(an3Var.o);
                                throw th2;
                            }
                        }
                        Log.d("Dictation", "tinyasr: file pass in " + an3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime3) + " ms");
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.U(an3Var.b);
                        while (!an3Var.k && !an3Var.l) {
                            Thread.sleep(10L);
                        }
                    }
                } catch (InterruptedException unused3) {
                }
                an3Var.b(an3Var.o);
                return;
            case 16:
                gl.F3((wx1) obj);
                return;
            case 17:
                ((fr3) obj).a(false);
                return;
            case 18:
                ((rt3) obj).a();
                return;
            case 19:
                gl.u1(((g7a) obj).b.getEditText());
                return;
            case 20:
                ((av3) obj).removeSelfFromStack();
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
                n01.u(((rv3) ((su) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 26:
                rv3 rv3Var = ((qv3) obj).a;
                rv3Var.r1.setVisibility(4);
                rv3Var.q1.setVisibility(4);
                ImageView imageView = rv3Var.w1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            case 27:
                cw3 cw3Var = (cw3) obj;
                ArrayList arrayList = cw3Var.y;
                ArrayList arrayList2 = cw3Var.x;
                if (cw3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = cw3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = cw3Var.w;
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
                        long j2 = cw3Var.K;
                        if (j2 != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j2;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = ce7.s1(cw3Var.b).j1(cw3Var.J);
                        ConnectionsManager.getInstance(cw3Var.b).sendRequest(tL_messages_setTyping, null);
                        cw3Var.r = 0;
                        cw3Var.w = null;
                        cw3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                    } catch (JSONException e2) {
                        cw3Var.r = 0;
                        cw3Var.w = null;
                        cw3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                        yc4.g(e2, true);
                    }
                }
                cw3Var.E = null;
                return;
            case 28:
                w21.e();
                an8 an8Var = new an8((e) new qu0((py7) obj), 14, false);
                an8Var.setOnDismissListener(new h5((byte) 6));
                an8Var.show();
                return;
            default:
                ((ow3) obj).F();
                return;
        }
    }
}
