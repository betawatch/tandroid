// default package

import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kb5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        ie5 ie5Var = (ie5) this.b;
        synchronized (ie5Var) {
            if (ie5Var.a) {
                return;
            }
            ie5Var.a = true;
            Runnable runnable = ie5Var.b;
            if (runnable != null) {
                runnable.run();
                ie5Var.b = null;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        l46 l46Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        switch (this.a) {
            case 0:
                ((ob5) this.b).k();
                return;
            case 1:
                ge5 ge5Var = (ge5) this.b;
                synchronized (ge5Var) {
                    if (ge5Var.a) {
                        return;
                    }
                    ge5Var.a = true;
                    Runnable runnable = ge5Var.b;
                    if (runnable != null) {
                        runnable.run();
                        ge5Var.b = null;
                    }
                    return;
                }
            case 2:
                ((qe5) this.b).close();
                return;
            case 3:
                a();
                return;
            case 4:
                he5 he5Var = (he5) this.b;
                he5Var.c = true;
                he5Var.a();
                return;
            case 5:
                kf5 kf5Var = (kf5) this.b;
                kf5Var.c("AUTH_CANCELED");
                kf5Var.e();
                if (lug.b == kf5Var) {
                    lug.b = null;
                    return;
                }
                return;
            case 6:
                ((gy7) this.b).dismiss();
                return;
            case 7:
                mh5 mh5Var = (mh5) this.b;
                mh5Var.b.j3.O(true);
                mh5Var.h0(true);
                return;
            case 8:
                vh5 vh5Var = (vh5) this.b;
                vh5Var.p = false;
                if (vh5Var.e != 0) {
                    vh5Var.n();
                    if (vh5Var.q) {
                        vh5Var.q = false;
                        vh5Var.c();
                        return;
                    }
                    if (vh5Var.e == 3) {
                        vh5Var.e();
                    } else {
                        vh5Var.d();
                    }
                    vh5Var.a.invalidate();
                    vh5Var.b.s();
                    return;
                }
                return;
            case 9:
                yk5 yk5Var = (yk5) this.b;
                nl5 nl5Var = yk5Var.f;
                kj5 kj5Var = nl5Var.k1;
                mz5 mz5Var = yk5Var.d;
                if (mz5Var != null) {
                    kj5Var.O0 = mz5Var;
                    kj5Var.u1 = null;
                    kj5Var.v1 = null;
                    yk5Var.d = null;
                }
                TLRPC.Chat O0 = wp7.w1(nl5Var.m1.a).O0(Long.valueOf(-yk5Var.e));
                mz5 a = mz5.a(0, O0);
                mz5 a2 = mz5.a(1, O0);
                if (mz5.e(yk5Var.b) == null) {
                    a2 = mz5.e(yk5Var.c);
                }
                kj5Var.setCreateThumbFromParent(false);
                kj5Var.H(null, a, a2, true);
                yk5Var.c = null;
                yk5Var.b = null;
                an.a4(nl5Var.I1);
                yk5Var.a(1.0f);
                return;
            case 10:
                wb wbVar = ((bl5) this.b).g;
                if (wbVar != null) {
                    wbVar.invalidate();
                    return;
                }
                return;
            case 11:
                ((pl5) this.b).invalidate();
                return;
            case 12:
                zl5 zl5Var = (zl5) this.b;
                GroupCallMessage groupCallMessage = zl5Var.L;
                if (groupCallMessage != null) {
                    zl5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    zl5Var.b.a(zl5Var.L.isSendError(), true);
                    return;
                }
                return;
            case 13:
                ((nm5) this.b).requestLayout();
                return;
            case 14:
                ((um5) this.b).h(true);
                return;
            case 15:
                dn5 dn5Var = (dn5) this.b;
                int i = dn5.c0;
                en5 en5Var = dn5Var.b0;
                bn5 bn5Var = en5Var.b;
                if (bn5Var != null) {
                    if (bn5Var.a.contains(dn5Var) || en5Var.b.c.contains(dn5Var)) {
                        en5Var.b.i(false);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                on5 on5Var = (on5) this.b;
                on5Var.T0 = null;
                on5Var.setVisibleParticipant(true);
                return;
            case 17:
                yo5 yo5Var = (yo5) this.b;
                yo5Var.x = null;
                yo5Var.y = null;
                yo5Var.H = null;
                yo5Var.I = null;
                yo5Var.K = null;
                yo5Var.J = null;
                yo5Var.L = 0.0d;
                yo5Var.m0(false, true);
                yo5Var.d.m(null, null, yo5Var.r, null);
                yo5Var.f.setAnimation(yo5Var.T);
                yo5Var.T.I(0);
                return;
            case 18:
                rw2.v(null, 2131749020, w51.b0(((ip5) this.b).c), R.raw.done, 36);
                return;
            case 19:
                fp3 fp3Var = ((cea) ((er5) this.b)).i0;
                if (fp3Var.A0.canScrollVertically(-1)) {
                    return;
                }
                fp3Var.z0.g1(0, 0);
                return;
            case 20:
                ((is5) this.b).b.a();
                return;
            case 21:
                yo0 yo0Var = (yo0) this.b;
                Utilities.g.b(new in4((Object) yo0Var, (Object) new ArrayList(((os5) yo0Var.c).f), (Object) ((os5) yo0Var.c).r, (byte) 24));
                return;
            case 22:
                ((jc5) this.b).e1();
                return;
            case 23:
                ((HttpGetFileTask) this.b).lambda$doInBackground$1();
                return;
            case 24:
                ((aa3) this.b).requestLayout();
                return;
            case 25:
                ((lz5) ((tl) this.b).b).e(null);
                return;
            case 26:
                g16 g16Var = (g16) this.b;
                ti9 ti9Var = g16Var.o1;
                if (g16Var.q1) {
                    ti9Var.getAnimatedDrawable().G(0);
                    ti9Var.setAnimation(g16Var.r1);
                    ti9Var.d();
                    return;
                }
                return;
            case 27:
                m46 m46Var = (m46) this.b;
                l46 l46Var2 = m46Var.M;
                int i2 = fqd.X5;
                int v0 = fqd.v0(null, i2, false);
                int i3 = l46.H;
                l46Var2.a(R.drawable.intro_powerful_mask, 17, v0, true);
                m46Var.M.c();
                l46 l46Var3 = m46Var.M;
                l46Var3.b(l46Var3.w, 23, true);
                m46Var.M.d();
                Intro.a(fqd.v0(null, i2, false));
                return;
            case 28:
                j46 j46Var = (j46) this.b;
                long currentTimeMillis = System.currentTimeMillis();
                m46 m46Var2 = (m46) j46Var.b;
                Intro.setPage(m46Var2.L);
                Intro.setDate((currentTimeMillis - m46Var2.N) / 1000.0f);
                Intro.onDrawFrame(0);
                l46 l46Var4 = m46Var2.M;
                if (l46Var4 == null || !l46Var4.isAlive() || (eGLDisplay = (l46Var = m46Var2.M).c) == null || (eGLSurface = l46Var.f) == null) {
                    return;
                }
                try {
                    l46Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                m46 m46Var3 = (m46) ((fx0) this.b).c;
                m46Var3.presentFragment(new vu6(), true);
                m46Var3.Q = true;
                return;
        }
    }
}
