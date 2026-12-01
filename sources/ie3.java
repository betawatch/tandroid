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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ie3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x01e0, code lost:
    
        r9 = org.telegram.ui.Dictation.DictationAsr.nativeFileNext(r3);
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        lta ltaVar;
        j84 j84Var;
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
                se3 se3Var = (se3) obj;
                if (!se3Var.g.A0 || Build.VERSION.SDK_INT < 32 || (ltaVar = se3Var.i) == null || !ltaVar.b || (j84Var = se3Var.a) == null) {
                    return;
                }
                j84Var.h.c(10, null).b();
                return;
            case 1:
                ((we3) obj).i.t();
                return;
            case 2:
                yx0[] yx0VarArr = (yx0[]) obj;
                yx0 yx0Var = yx0VarArr[0];
                if (yx0Var != null) {
                    yx0Var.dismiss();
                    yx0VarArr[0] = null;
                    return;
                }
                return;
            case 3:
                tr3 q = tr3.q(((k5) obj).a);
                q.getMessagesStorage().a.c(new pr3(q, objArr == true ? 1 : 0));
                return;
            case 4:
                ((xl3) obj).updateColors();
                return;
            case 5:
                ((aec) obj).updateColors();
                return;
            case 6:
                ((l9) obj).updateColors();
                return;
            case 7:
                ((yk3) ((ro2) obj).b).g0.setAlpha(1.0f);
                return;
            case 8:
                Bundle bundle = new Bundle();
                yk3 yk3Var = ((jk3) obj).a;
                i = ((e) yk3Var).currentAccount;
                bundle.putLong("user_id", bgc.h(i).e());
                bundle.putBoolean("my_profile", true);
                yk3Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                yk3 yk3Var2 = ((mk3) obj).I0;
                yk3Var2.showDialog(new np8((e) yk3Var2, 9, true));
                yk3Var2.A0.setIsEditing(false);
                yk3Var2.c5(false);
                return;
            case 10:
                yk3 yk3Var3 = ((pk3) obj).b;
                yk3Var3.A0.setIsEditing(true);
                yk3Var3.c5(true);
                return;
            case 11:
                zk3 zk3Var = (zk3) obj;
                zk3Var.a.a(!r1.f, true);
                gl.e3(zk3Var.f, 3000L);
                return;
            case 12:
                ((d2a) obj).W(false);
                return;
            case 13:
                en3 en3Var = ((cn3) obj).d;
                en3Var.s = false;
                en3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(en3Var);
                en3Var.G = 0L;
                gxc gxcVar = (gxc) en3Var;
                ixc ixcVar = gxcVar.M;
                if (ixcVar.d == gxcVar) {
                    ixcVar.h();
                    return;
                }
                return;
            case 14:
                ((gn3) obj).c(null, null);
                return;
            case 15:
                wn3 wn3Var = (wn3) obj;
                long h = DictationAsr.h(wn3Var.b);
                if (h == 0) {
                    wn3Var.b(wn3Var.o);
                    return;
                }
                DictationAsr.R();
                yn3 yn3Var = wn3Var.a;
                synchronized (yn3Var.a) {
                    z = yn3Var.d;
                }
                if (!z) {
                    String a = wn3Var.b.a(wn3Var.c);
                    String str = a.split(",")[0];
                    nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, vja.o() == 0 ? 2 : 4);
                    StringBuilder sb = new StringBuilder("tinyasr: session ");
                    sw6.v(sb, wn3Var.b.a, " in ", a, " (from ");
                    sb.append(str);
                    sb.append("), audio from 0 ms");
                    Log.d("Dictation", sb.toString());
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i2 = 0;
                    while (true) {
                        try {
                            if (!wn3Var.l) {
                                boolean z2 = wn3Var.k;
                                int c = wn3Var.a.c() - i2;
                                if (c >= 2) {
                                    int min = Math.min(10240, c & (-2)) + i2;
                                    byte[] b2 = wn3Var.a.b(i2, min);
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                    nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b2, 0, b2.length);
                                    wn3Var.a(nativeSessionPush);
                                    j += SystemClock.elapsedRealtime() - elapsedRealtime2;
                                    wn3Var.m = min;
                                    i2 = min;
                                } else if (z2) {
                                    nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                    wn3Var.a(nativeSessionFinish);
                                    Log.d("Dictation", "tinyasr: finished, " + (i2 / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                } else {
                                    Thread.sleep(40L);
                                }
                            }
                        } catch (InterruptedException unused) {
                        } catch (Throwable th) {
                            DictationAsr.nativeSessionFree(nativeSessionNew);
                            DictationAsr.V(wn3Var.b);
                            throw th;
                        }
                    }
                    DictationAsr.nativeSessionFree(nativeSessionNew);
                    DictationAsr.V(wn3Var.b);
                    wn3Var.b(wn3Var.o);
                    return;
                }
                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                yn3 yn3Var2 = wn3Var.a;
                byte[] b3 = yn3Var2.b(0, yn3Var2.c());
                wn3Var.m = b3.length;
                int length = b3.length / 2;
                float[] fArr = new float[length];
                for (int i3 = 0; i3 < length; i3++) {
                    int i4 = i3 << 1;
                    fArr[i3] = ((short) ((b3[i4] & 255) | (b3[i4 + 1] << 8))) / 32768.0f;
                }
                nativeFileNew = DictationAsr.nativeFileNew(h, fArr, wn3Var.b.a(wn3Var.c), vja.o() == 0 ? 2 : 4);
                try {
                    if (nativeFileNew == 0) {
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.V(wn3Var.b);
                        while (!wn3Var.k && !wn3Var.l) {
                            Thread.sleep(10L);
                        }
                    } else {
                        while (!wn3Var.l && nativeFileNext != null) {
                            try {
                                try {
                                    DictationAsr.m(wn3Var.e, new JSONArray(nativeFileNext), null);
                                } catch (Exception e) {
                                    Log.e("Dictation", "tinyasr: words " + nativeFileNext, e);
                                }
                                wn3Var.b(null);
                            } catch (Throwable th2) {
                                if (nativeFileNew != 0) {
                                    DictationAsr.nativeFileFree(nativeFileNew);
                                }
                                DictationAsr.V(wn3Var.b);
                                while (!wn3Var.k && !wn3Var.l) {
                                    try {
                                        Thread.sleep(10L);
                                    } catch (InterruptedException unused2) {
                                    }
                                }
                                wn3Var.b(wn3Var.o);
                                throw th2;
                            }
                        }
                        Log.d("Dictation", "tinyasr: file pass in " + wn3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime3) + " ms");
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.V(wn3Var.b);
                        while (!wn3Var.k && !wn3Var.l) {
                            Thread.sleep(10L);
                        }
                    }
                } catch (InterruptedException unused3) {
                }
                wn3Var.b(wn3Var.o);
                return;
            case 16:
                gl.F3((iy1) obj);
                return;
            case 17:
                ((ds3) obj).a(false);
                return;
            case 18:
                ((qu3) obj).a();
                return;
            case 19:
                gl.u1(((q9a) obj).b.getEditText());
                return;
            case 20:
                ((uv3) obj).e();
                return;
            case 21:
                ((cw3) obj).removeSelfFromStack();
                return;
            case 22:
                ((EglBase10Impl.EglConnection) obj).lambda$new$0();
                return;
            case 23:
                ((EglBase14Impl.EglConnection) obj).lambda$new$0();
                return;
            case 24:
                ((EglRenderer) obj).renderFrameOnRenderThread();
                return;
            case 25:
                ((EglBase.EglConnection) obj).release();
                return;
            case 26:
                y01.u(((sw3) ((ru) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 27:
                sw3 sw3Var = ((rw3) obj).a;
                sw3Var.n1.setVisibility(4);
                sw3Var.m1.setVisibility(4);
                ImageView imageView = sw3Var.s1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            case 28:
                dx3 dx3Var = (dx3) obj;
                ArrayList arrayList = dx3Var.y;
                ArrayList arrayList2 = dx3Var.x;
                if (dx3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = dx3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = dx3Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new TLRPC.TL_dataJSON();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList.get(i5)).intValue() + 1);
                            jSONObject2.put("t", ((Long) arrayList2.get(i5)).longValue() / 1000.0f);
                            jSONArray.put(i5, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tL_sendMessageEmojiInteraction.interaction.data = jSONObject.toString();
                        TLRPC.TL_messages_setTyping tL_messages_setTyping = new TLRPC.TL_messages_setTyping();
                        long j2 = dx3Var.K;
                        if (j2 != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j2;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = fg7.s1(dx3Var.b).j1(dx3Var.J);
                        ConnectionsManager.getInstance(dx3Var.b).sendRequest(tL_messages_setTyping, null);
                        dx3Var.r = 0;
                        dx3Var.w = null;
                        dx3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                    } catch (JSONException e2) {
                        dx3Var.r = 0;
                        dx3Var.w = null;
                        dx3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                        ae4.g(e2, true);
                    }
                }
                dx3Var.E = null;
                return;
            default:
                h31.e();
                np8 np8Var = new np8((e) new cv0((a18) obj), 14, false);
                np8Var.setOnDismissListener(new h5((byte) 6));
                np8Var.show();
                return;
        }
    }
}
