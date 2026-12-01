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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tb5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xu5 xu5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ub5 ub5Var = (ub5) obj;
                jc5 jc5Var = ub5Var.f;
                ga5 ga5Var = jc5Var.h1;
                iq5 iq5Var = ub5Var.d;
                if (iq5Var != null) {
                    ga5Var.L0 = iq5Var;
                    ga5Var.r1 = null;
                    ga5Var.s1 = null;
                    ub5Var.d = null;
                }
                TLRPC.Chat M0 = fg7.s1(jc5Var.j1.a).M0(Long.valueOf(-ub5Var.e));
                iq5 a = iq5.a(0, M0);
                iq5 a2 = iq5.a(1, M0);
                if (iq5.e(ub5Var.b) == null) {
                    a2 = iq5.e(ub5Var.c);
                }
                ga5Var.setCreateThumbFromParent(false);
                ga5Var.H(null, a, a2, true);
                ub5Var.c = null;
                ub5Var.b = null;
                gl.W3(jc5Var.F1);
                ub5Var.a(1.0f);
                break;
            case 1:
                sb sbVar = ((xb5) obj).g;
                if (sbVar != null) {
                    sbVar.invalidate();
                    break;
                }
                break;
            case 2:
                ((lc5) obj).invalidate();
                break;
            case 3:
                vc5 vc5Var = (vc5) obj;
                GroupCallMessage groupCallMessage = vc5Var.I;
                if (groupCallMessage != null) {
                    vc5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    vc5Var.b.a(vc5Var.I.isSendError(), true);
                    break;
                }
                break;
            case 4:
                ((kd5) obj).requestLayout();
                break;
            case 5:
                ((rd5) obj).h(true);
                break;
            case 6:
                be5 be5Var = (be5) obj;
                int i = be5.W;
                ce5 ce5Var = be5Var.V;
                zd5 zd5Var = ce5Var.b;
                if (zd5Var != null) {
                    if (zd5Var.a.contains(be5Var) || ce5Var.b.c.contains(be5Var)) {
                        ce5Var.b.i(false);
                        break;
                    }
                }
                break;
            case 7:
                me5 me5Var = (me5) obj;
                me5Var.Q0 = null;
                me5Var.setVisibleParticipant(true);
                break;
            case 8:
                xf5 xf5Var = (xf5) obj;
                xf5Var.E = null;
                xf5Var.F = null;
                xf5Var.G = null;
                xf5Var.H = null;
                xf5Var.J = null;
                xf5Var.I = null;
                xf5Var.K = 0.0d;
                xf5Var.e0(false, true);
                xf5Var.d.n(null, null, xf5Var.r, null);
                xf5Var.f.setAnimation(xf5Var.S);
                xf5Var.S.H(0);
                break;
            case 9:
                et2.u(null, 2131749124, p31.b0(((hg5) obj).c), R.raw.done, 36);
                break;
            case 10:
                fk3 fk3Var = ((a2a) ((di5) obj)).f0;
                if (!fk3Var.x0.canScrollVertically(-1)) {
                    fk3Var.w0.g1(0, 0);
                    break;
                }
                break;
            case 11:
                ((hj5) obj).b.a();
                break;
            case 12:
                nm0 nm0Var = (nm0) obj;
                Utilities.g.c(new tg4((Object) nm0Var, (Object) new ArrayList(((nj5) nm0Var.c).f), (Object) ((nj5) nm0Var.c).r, (byte) 24));
                break;
            case 13:
                ((th4) obj).S();
                break;
            case 14:
                ((HttpGetFileTask) obj).lambda$doInBackground$1();
                break;
            case 15:
                ((hq5) ((zj) obj).b).e(null);
                break;
            case 16:
                ((ImageReceiver) obj).invalidate();
                break;
            case 17:
                ds5 ds5Var = (ds5) obj;
                w69 w69Var = ds5Var.l1;
                if (ds5Var.n1) {
                    w69Var.getAnimatedDrawable().F(0);
                    w69Var.setAnimation(ds5Var.o1);
                    w69Var.d();
                    break;
                }
                break;
            case 18:
                yu5 yu5Var = (yu5) obj;
                xu5 xu5Var2 = yu5Var.J;
                int i2 = etb.d6;
                int w0 = etb.w0(null, i2, false);
                int i3 = xu5.E;
                xu5Var2.a(R.drawable.intro_powerful_mask, 17, w0, true);
                yu5Var.J.c();
                xu5 xu5Var3 = yu5Var.J;
                xu5Var3.b(xu5Var3.w, 23, true);
                yu5Var.J.d();
                Intro.a(etb.w0(null, i2, false));
                break;
            case 19:
                long currentTimeMillis = System.currentTimeMillis();
                yu5 yu5Var2 = (yu5) ((wu5) obj).b;
                Intro.setPage(yu5Var2.I);
                Intro.setDate((currentTimeMillis - yu5Var2.K) / 1000.0f);
                Intro.onDrawFrame(0);
                xu5 xu5Var4 = yu5Var2.J;
                if (xu5Var4 != null && xu5Var4.isAlive() && (eGLDisplay = (xu5Var = yu5Var2.J).c) != null && (eGLSurface = xu5Var.f) != null) {
                    try {
                        xu5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 20:
                yu5 yu5Var3 = (yu5) ((av0) obj).c;
                yu5Var3.presentFragment(new xk6(), true);
                yu5Var3.N = true;
                break;
            case 21:
                ((xu5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 22:
                hv5 hv5Var = (hv5) obj;
                hv5Var.f.e.smoothScrollTo(0, hv5Var.getHeight());
                break;
            case 23:
                ((VideoFrame.I420Buffer) obj).release();
                break;
            case 24:
                pl4 pl4Var = (pl4) obj;
                t06 t06Var = (t06) pl4Var.c;
                if (t06Var != t06.b) {
                    if (t06Var == t06.c) {
                        pl4Var.a(t06.d, true);
                        break;
                    }
                } else {
                    pl4Var.a(t06.a, true);
                    break;
                }
                break;
            case 25:
                m16 m16Var = ((ug8) obj).Q1;
                if (m16Var != null) {
                    m16Var.D0();
                    break;
                }
                break;
            case 26:
                ((x01) obj).b();
                break;
            case 27:
                ((t46) obj).a.B0.setVisibility(8);
                break;
            case 28:
                e56 e56Var = (e56) obj;
                LaunchActivity launchActivity = e56Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.G();
                if (z != launchActivity.N0) {
                    e56Var.requestLayout();
                    break;
                }
                break;
            default:
                o76 o76Var = ((g76) obj).c;
                o76Var.n1.presentFragment(w6b.e0(o76Var.Z0(), true));
                break;
        }
    }
}
