// default package

import android.os.Looper;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c55(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pt5 pt5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((z55) obj).close();
                return;
            case 1:
                r55 r55Var = (r55) obj;
                synchronized (r55Var) {
                    if (r55Var.a) {
                        return;
                    }
                    r55Var.a = true;
                    Runnable runnable = r55Var.b;
                    if (runnable != null) {
                        runnable.run();
                        r55Var.b = null;
                    }
                    return;
                }
            case 2:
                q55 q55Var = (q55) obj;
                q55Var.c = true;
                q55Var.a();
                return;
            case 3:
                u65 u65Var = (u65) obj;
                u65Var.c("AUTH_CANCELED");
                u65Var.e();
                if (ryh.b == u65Var) {
                    ryh.b = null;
                    return;
                }
                return;
            case 4:
                ((zl7) obj).dismiss();
                return;
            case 5:
                w85 w85Var = (w85) obj;
                w85Var.b.j3.O(true);
                w85Var.e0(true);
                return;
            case 6:
                f95 f95Var = (f95) obj;
                f95Var.p = false;
                if (f95Var.e != 0) {
                    f95Var.n();
                    if (f95Var.q) {
                        f95Var.q = false;
                        f95Var.c();
                        return;
                    }
                    if (f95Var.e == 3) {
                        f95Var.e();
                    } else {
                        f95Var.d();
                    }
                    f95Var.a.invalidate();
                    f95Var.b.B();
                    return;
                }
                return;
            case 7:
                gb5 gb5Var = (gb5) obj;
                vb5 vb5Var = gb5Var.f;
                ja5 ja5Var = vb5Var.k1;
                vo5 vo5Var = gb5Var.d;
                if (vo5Var != null) {
                    ja5Var.O0 = vo5Var;
                    ja5Var.u1 = null;
                    ja5Var.v1 = null;
                    gb5Var.d = null;
                }
                jlb O0 = rd7.w1(vb5Var.m1.a).O0(Long.valueOf(-gb5Var.e));
                vo5 a = vo5.a(0, O0);
                vo5 a2 = vo5.a(1, O0);
                if (vo5.e(gb5Var.b) == null) {
                    a2 = vo5.e(gb5Var.c);
                }
                ja5Var.setCreateThumbFromParent(false);
                ja5Var.H(null, a, a2, true);
                gb5Var.c = null;
                gb5Var.b = null;
                pm.a4(vb5Var.I1);
                gb5Var.a(1.0f);
                return;
            case 8:
                wb wbVar = ((jb5) obj).g;
                if (wbVar != null) {
                    wbVar.invalidate();
                    return;
                }
                return;
            case 9:
                ((da5) obj).invalidate();
                return;
            case 10:
                gc5 gc5Var = (gc5) obj;
                GroupCallMessage groupCallMessage = gc5Var.L;
                if (groupCallMessage != null) {
                    gc5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    gc5Var.b.a(gc5Var.L.isSendError(), true);
                    return;
                }
                return;
            case 11:
                ((uc5) obj).requestLayout();
                return;
            case 12:
                ((ad5) obj).h(true);
                return;
            case 13:
                id5 id5Var = (id5) obj;
                int i = id5.c0;
                tw0 tw0Var = id5Var.b0;
                gd5 gd5Var = (gd5) tw0Var.c;
                if (gd5Var != null) {
                    if (gd5Var.a.contains(id5Var) || ((gd5) tw0Var.c).c.contains(id5Var)) {
                        ((gd5) tw0Var.c).i(false);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                nd5 nd5Var = (nd5) obj;
                nd5Var.T0 = null;
                nd5Var.setVisibleParticipant(true);
                return;
            case 15:
                ue5 ue5Var = (ue5) obj;
                ue5Var.x = null;
                ue5Var.y = null;
                ue5Var.H = null;
                ue5Var.I = null;
                ue5Var.K = null;
                ue5Var.J = null;
                ue5Var.L = 0.0d;
                ue5Var.k0(false, true);
                ue5Var.d.m(null, null, ue5Var.r, null);
                ue5Var.f.setAnimation(ue5Var.T);
                ue5Var.T.I(0);
                return;
            case 16:
                sr2.u(null, 2131749020, d41.b0((gf5) ((xy) obj).d), R.raw.done, 36);
                return;
            case 17:
                mj3 mj3Var = ((sw9) obj).i0;
                if (mj3Var.A0.canScrollVertically(-1)) {
                    return;
                }
                mj3Var.z0.g1(0, 0);
                return;
            case 18:
                ((vh5) obj).b.a();
                return;
            case 19:
                tn0 tn0Var = (tn0) obj;
                Utilities.g.b(new pf4((Object) tn0Var, (Object) new ArrayList(((bi5) tn0Var.c).f), (Object) ((bi5) tn0Var.c).r, (byte) 25));
                return;
            case 20:
                ((se3) obj).q0();
                return;
            case 21:
                ((HttpGetFileTask) obj).lambda$doInBackground$1();
                return;
            case 22:
                ((m43) obj).requestLayout();
                return;
            case 23:
                ((uo5) ((il) obj).b).e(null);
                return;
            case 24:
                mq5 mq5Var = (mq5) obj;
                p39 p39Var = mq5Var.o1;
                if (mq5Var.q1) {
                    p39Var.getAnimatedDrawable().G(0);
                    p39Var.setAnimation(mq5Var.r1);
                    p39Var.d();
                    return;
                }
                return;
            case 25:
                qt5 qt5Var = (qt5) obj;
                pt5 pt5Var2 = qt5Var.M;
                int i2 = eve.X5;
                int v0 = eve.v0(null, i2, false);
                int i3 = pt5.H;
                pt5Var2.a(R.drawable.intro_powerful_mask, 17, v0, true);
                qt5Var.M.c();
                pt5 pt5Var3 = qt5Var.M;
                pt5Var3.b(pt5Var3.w, 23, true);
                qt5Var.M.d();
                Intro.a(eve.v0(null, i2, false));
                return;
            case 26:
                long currentTimeMillis = System.currentTimeMillis();
                qt5 qt5Var2 = (qt5) ((ot5) obj).b;
                Intro.setPage(qt5Var2.L);
                Intro.setDate((currentTimeMillis - qt5Var2.N) / 1000.0f);
                Intro.onDrawFrame(0);
                pt5 pt5Var4 = qt5Var2.M;
                if (pt5Var4 == null || !pt5Var4.isAlive() || (eGLDisplay = (pt5Var = qt5Var2.M).c) == null || (eGLSurface = pt5Var.f) == null) {
                    return;
                }
                try {
                    pt5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 27:
                qt5 qt5Var3 = (qt5) ((qv0) obj).c;
                qt5Var3.presentFragment(new pj6(), true);
                qt5Var3.Q = true;
                return;
            case 28:
                ((pt5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                yt5 yt5Var = (yt5) obj;
                yt5Var.f.e.smoothScrollTo(0, yt5Var.getHeight());
                return;
        }
    }
}
