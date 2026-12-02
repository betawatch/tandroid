// default package

import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import android.widget.ImageView;
import org.json.JSONArray;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ProfileActivity;
import org.webrtc.EglBase;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ie3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0105, code lost:
    
        r3 = org.telegram.ui.Dictation.DictationAsr.nativeFileNext(r5);
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        mta mtaVar;
        i84 i84Var;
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
                if (!se3Var.g.A0 || Build.VERSION.SDK_INT < 32 || (mtaVar = se3Var.i) == null || !mtaVar.b || (i84Var = se3Var.a) == null) {
                    return;
                }
                i84Var.h.c(10, null).b();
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
                sr3 q = sr3.q(((k5) obj).a);
                q.getMessagesStorage().a.c(new or3(q, objArr == true ? 1 : 0));
                return;
            case 4:
                ((xl3) obj).updateColors();
                return;
            case 5:
                ((cec) obj).updateColors();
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
                bundle.putLong("user_id", dgc.h(i).e());
                bundle.putBoolean("my_profile", true);
                yk3Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                yk3 yk3Var2 = ((mk3) obj).I0;
                yk3Var2.showDialog(new op8((e) yk3Var2, 9, true));
                yk3Var2.A0.setIsEditing(false);
                yk3Var2.d5(false);
                return;
            case 10:
                yk3 yk3Var3 = ((pk3) obj).b;
                yk3Var3.A0.setIsEditing(true);
                yk3Var3.d5(true);
                return;
            case 11:
                zk3 zk3Var = (zk3) obj;
                zk3Var.a.a(!r1.f, true);
                gl.e3(zk3Var.f, 3000L);
                return;
            case 12:
                ((e2a) obj).W(false);
                return;
            case 13:
                c2a c2aVar = (c2a) obj;
                pi4 pi4Var = c2aVar.B0;
                if (pi4Var != null) {
                    ((di3) pi4Var).i(false, null, c2aVar.z0, c2aVar.A0);
                    return;
                }
                return;
            case 14:
                xm3 xm3Var = (xm3) obj;
                xm3Var.c = um3.d;
                xm3Var.J.clear();
                int i2 = xm3Var.G0;
                if (i2 >= 0 && i2 < xm3Var.b()) {
                    xm3Var.g(xm3Var.G0);
                }
                xm3Var.P();
                return;
            case 15:
                dn3 dn3Var = ((bn3) obj).d;
                dn3Var.s = false;
                dn3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(dn3Var);
                dn3Var.G = 0L;
                hxc hxcVar = (hxc) dn3Var;
                jxc jxcVar = hxcVar.M;
                if (jxcVar.d == hxcVar) {
                    jxcVar.h();
                    return;
                }
                return;
            case 16:
                ((fn3) obj).c(null, null);
                return;
            case 17:
                vn3 vn3Var = (vn3) obj;
                long h = DictationAsr.h(vn3Var.b);
                if (h == 0) {
                    vn3Var.b(vn3Var.o);
                    return;
                }
                DictationAsr.R();
                xn3 xn3Var = vn3Var.a;
                synchronized (xn3Var.a) {
                    z = xn3Var.d;
                }
                if (!z) {
                    String a = vn3Var.b.a(vn3Var.c);
                    String str = a.split(",")[0];
                    nativeSessionNew = DictationAsr.nativeSessionNew(h, a, str, wja.o() == 0 ? 2 : 4);
                    StringBuilder sb = new StringBuilder("tinyasr: session ");
                    rw6.v(sb, vn3Var.b.a, " in ", a, " (from ");
                    sb.append(str);
                    sb.append("), audio from 0 ms");
                    Log.d("Dictation", sb.toString());
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i3 = 0;
                    while (true) {
                        try {
                            if (!vn3Var.l) {
                                boolean z2 = vn3Var.k;
                                int c = vn3Var.a.c() - i3;
                                if (c >= 2) {
                                    int min = Math.min(10240, c & (-2)) + i3;
                                    byte[] b2 = vn3Var.a.b(i3, min);
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                    nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b2, 0, b2.length);
                                    vn3Var.a(nativeSessionPush);
                                    j += SystemClock.elapsedRealtime() - elapsedRealtime2;
                                    vn3Var.m = min;
                                    i3 = min;
                                } else if (z2) {
                                    nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                    vn3Var.a(nativeSessionFinish);
                                    Log.d("Dictation", "tinyasr: finished, " + (i3 / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                } else {
                                    Thread.sleep(40L);
                                }
                            }
                        } catch (InterruptedException unused) {
                        } catch (Throwable th) {
                            DictationAsr.nativeSessionFree(nativeSessionNew);
                            DictationAsr.V(vn3Var.b);
                            throw th;
                        }
                    }
                    DictationAsr.nativeSessionFree(nativeSessionNew);
                    DictationAsr.V(vn3Var.b);
                    vn3Var.b(vn3Var.o);
                    return;
                }
                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                xn3 xn3Var2 = vn3Var.a;
                byte[] b3 = xn3Var2.b(0, xn3Var2.c());
                vn3Var.m = b3.length;
                int length = b3.length / 2;
                float[] fArr = new float[length];
                for (int i4 = 0; i4 < length; i4++) {
                    int i5 = i4 << 1;
                    fArr[i4] = ((short) ((b3[i5] & 255) | (b3[i5 + 1] << 8))) / 32768.0f;
                }
                nativeFileNew = DictationAsr.nativeFileNew(h, fArr, vn3Var.b.a(vn3Var.c), wja.o() == 0 ? 2 : 4);
                try {
                    if (nativeFileNew == 0) {
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.V(vn3Var.b);
                        while (!vn3Var.k && !vn3Var.l) {
                            Thread.sleep(10L);
                        }
                    } else {
                        while (!vn3Var.l && nativeFileNext != null) {
                            try {
                                try {
                                    DictationAsr.m(vn3Var.e, new JSONArray(nativeFileNext), null);
                                } catch (Exception e) {
                                    Log.e("Dictation", "tinyasr: words " + nativeFileNext, e);
                                }
                                vn3Var.b(null);
                            } catch (Throwable th2) {
                                if (nativeFileNew != 0) {
                                    DictationAsr.nativeFileFree(nativeFileNew);
                                }
                                DictationAsr.V(vn3Var.b);
                                while (!vn3Var.k && !vn3Var.l) {
                                    try {
                                        Thread.sleep(10L);
                                    } catch (InterruptedException unused2) {
                                    }
                                }
                                vn3Var.b(vn3Var.o);
                                throw th2;
                            }
                        }
                        Log.d("Dictation", "tinyasr: file pass in " + vn3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime3) + " ms");
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.V(vn3Var.b);
                        while (!vn3Var.k && !vn3Var.l) {
                            Thread.sleep(10L);
                        }
                    }
                } catch (InterruptedException unused3) {
                }
                vn3Var.b(vn3Var.o);
                return;
            case 18:
                gl.F3((iy1) obj);
                return;
            case 19:
                ((cs3) obj).a(false);
                return;
            case 20:
                ((pu3) obj).a();
                return;
            case 21:
                gl.u1(((r9a) obj).b.getEditText());
                return;
            case 22:
                ((tv3) obj).e();
                return;
            case 23:
                ((bw3) obj).removeSelfFromStack();
                return;
            case 24:
                ((EglBase10Impl.EglConnection) obj).lambda$new$0();
                return;
            case 25:
                ((EglBase14Impl.EglConnection) obj).lambda$new$0();
                return;
            case 26:
                ((EglRenderer) obj).renderFrameOnRenderThread();
                return;
            case 27:
                ((EglBase.EglConnection) obj).release();
                return;
            case 28:
                y01.u(((rw3) ((ru) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            default:
                rw3 rw3Var = ((qw3) obj).a;
                rw3Var.n1.setVisibility(4);
                rw3Var.m1.setVisibility(4);
                ImageView imageView = rw3Var.s1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
        }
    }
}
