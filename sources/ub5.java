// default package

import android.os.Looper;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ub5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ub5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fy5 fy5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vb5 vb5Var = (vb5) obj;
                vb5Var.b.h3.O(true);
                vb5Var.a0(true);
                break;
            case 1:
                dc5 dc5Var = (dc5) obj;
                dc5Var.p = false;
                if (dc5Var.e != 0) {
                    dc5Var.j();
                    if (!dc5Var.q) {
                        if (dc5Var.e == 3) {
                            dc5Var.d();
                        } else {
                            dc5Var.c();
                        }
                        dc5Var.a.invalidate();
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) dc5Var.b.a;
                        boolean z = ChatAttachAlertPhotoLayout.W1;
                        chatAttachAlertPhotoLayout.X0();
                        chatAttachAlertPhotoLayout.o();
                        break;
                    } else {
                        dc5Var.q = false;
                        dc5Var.b();
                        break;
                    }
                }
                break;
            case 2:
                df5 df5Var = (df5) obj;
                sf5 sf5Var = df5Var.f;
                qd5 qd5Var = sf5Var.h1;
                qt5 qt5Var = df5Var.d;
                if (qt5Var != null) {
                    qd5Var.L0 = qt5Var;
                    qd5Var.r1 = null;
                    qd5Var.s1 = null;
                    df5Var.d = null;
                }
                TLRPC.Chat M0 = ij7.s1(sf5Var.j1.a).M0(Long.valueOf(-df5Var.e));
                qt5 a = qt5.a(0, M0);
                qt5 a2 = qt5.a(1, M0);
                if (qt5.e(df5Var.b) == null) {
                    a2 = qt5.e(df5Var.c);
                }
                qd5Var.setCreateThumbFromParent(false);
                qd5Var.H(null, a, a2, true);
                df5Var.c = null;
                df5Var.b = null;
                bm.Y3(sf5Var.F1);
                df5Var.a(1.0f);
                break;
            case 3:
                wb wbVar = ((gf5) obj).g;
                if (wbVar != null) {
                    wbVar.invalidate();
                    break;
                }
                break;
            case 4:
                ((uf5) obj).invalidate();
                break;
            case 5:
                eg5 eg5Var = (eg5) obj;
                GroupCallMessage groupCallMessage = eg5Var.I;
                if (groupCallMessage != null) {
                    eg5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    eg5Var.b.a(eg5Var.I.isSendError(), true);
                    break;
                }
                break;
            case 6:
                ((tg5) obj).requestLayout();
                break;
            case 7:
                ((ah5) obj).h(true);
                break;
            case 8:
                jh5 jh5Var = (jh5) obj;
                int i = jh5.W;
                kh5 kh5Var = jh5Var.V;
                hh5 hh5Var = kh5Var.b;
                if (hh5Var != null) {
                    if (hh5Var.a.contains(jh5Var) || kh5Var.b.c.contains(jh5Var)) {
                        kh5Var.b.i(false);
                        break;
                    }
                }
                break;
            case 9:
                uh5 uh5Var = (uh5) obj;
                uh5Var.Q0 = null;
                uh5Var.setVisibleParticipant(true);
                break;
            case 10:
                ej5 ej5Var = (ej5) obj;
                ej5Var.x = null;
                ej5Var.y = null;
                ej5Var.E = null;
                ej5Var.F = null;
                ej5Var.H = null;
                ej5Var.G = null;
                ej5Var.I = 0.0d;
                ej5Var.f0(false, true);
                ej5Var.d.n(null, null, ej5Var.r, null);
                ej5Var.f.setAnimation(ej5Var.Q);
                ej5Var.Q.I(0);
                break;
            case 11:
                zu2.u(null, 2131749099, m41.b0(((oj5) obj).c), R.raw.done, 36);
                break;
            case 12:
                ul3 ul3Var = ((x5a) ((ll5) obj)).f0;
                if (!ul3Var.x0.canScrollVertically(-1)) {
                    ul3Var.w0.g1(0, 0);
                    break;
                }
                break;
            case 13:
                ((pm5) obj).b.a();
                break;
            case 14:
                ln0 ln0Var = (ln0) obj;
                Utilities.g.b(new mj4((Object) ln0Var, (Object) new ArrayList(((vm5) ln0Var.c).f), (Object) ((vm5) ln0Var.c).r, (byte) 22));
                break;
            case 15:
                ((ul4) obj).w();
                break;
            case 16:
                ((HttpGetFileTask) obj).lambda$doInBackground$1();
                break;
            case 17:
                ((d83) obj).requestLayout();
                break;
            case 18:
                ((pt5) ((uk) obj).b).e(null);
                break;
            case 19:
                ((ImageReceiver) obj).invalidate();
                break;
            case 20:
                lv5 lv5Var = (lv5) obj;
                db9 db9Var = lv5Var.l1;
                if (lv5Var.n1) {
                    db9Var.getAnimatedDrawable().G(0);
                    db9Var.setAnimation(lv5Var.o1);
                    db9Var.d();
                    break;
                }
                break;
            case 21:
                gy5 gy5Var = (gy5) obj;
                fy5 fy5Var2 = gy5Var.J;
                int i2 = vxb.X5;
                int v0 = vxb.v0(null, i2, false);
                int i3 = fy5.E;
                fy5Var2.a(R.drawable.intro_powerful_mask, 17, v0, true);
                gy5Var.J.c();
                fy5 fy5Var3 = gy5Var.J;
                fy5Var3.b(fy5Var3.w, 23, true);
                gy5Var.J.d();
                Intro.a(vxb.v0(null, i2, false));
                break;
            case 22:
                long currentTimeMillis = System.currentTimeMillis();
                gy5 gy5Var2 = (gy5) ((ey5) obj).b;
                Intro.setPage(gy5Var2.I);
                Intro.setDate((currentTimeMillis - gy5Var2.K) / 1000.0f);
                Intro.onDrawFrame(0);
                fy5 fy5Var4 = gy5Var2.J;
                if (fy5Var4 != null && fy5Var4.isAlive() && (eGLDisplay = (fy5Var = gy5Var2.J).c) != null && (eGLSurface = fy5Var.f) != null) {
                    try {
                        fy5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 23:
                gy5 gy5Var3 = (gy5) ((xv0) obj).c;
                gy5Var3.presentFragment(new io6(), true);
                gy5Var3.N = true;
                break;
            case 24:
                ((fy5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 25:
                py5 py5Var = (py5) obj;
                py5Var.f.e.smoothScrollTo(0, py5Var.getHeight());
                break;
            case 26:
                ((VideoFrame.I420Buffer) obj).release();
                break;
            case 27:
                mn4 mn4Var = (mn4) obj;
                c46 c46Var = (c46) mn4Var.c;
                if (c46Var != c46.b) {
                    if (c46Var == c46.c) {
                        mn4Var.a(c46.d, true);
                        break;
                    }
                } else {
                    mn4Var.a(c46.a, true);
                    break;
                }
                break;
            case 28:
                v46 v46Var = ((vk8) obj).B1;
                if (v46Var != null) {
                    v46Var.D0();
                    break;
                }
                break;
            default:
                ((u11) obj).b();
                break;
        }
    }
}
