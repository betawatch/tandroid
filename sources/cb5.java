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
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cb5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jx5 jx5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                db5 db5Var = (db5) obj;
                db5Var.b.h3.O(true);
                db5Var.a0(true);
                break;
            case 1:
                ie5 ie5Var = (ie5) obj;
                xe5 xe5Var = ie5Var.f;
                vc5 vc5Var = xe5Var.h1;
                vs5 vs5Var = ie5Var.d;
                if (vs5Var != null) {
                    vc5Var.L0 = vs5Var;
                    vc5Var.r1 = null;
                    vc5Var.s1 = null;
                    ie5Var.d = null;
                }
                TLRPC.Chat M0 = li7.s1(xe5Var.j1.a).M0(Long.valueOf(-ie5Var.e));
                vs5 a = vs5.a(0, M0);
                vs5 a2 = vs5.a(1, M0);
                if (vs5.e(ie5Var.b) == null) {
                    a2 = vs5.e(ie5Var.c);
                }
                vc5Var.setCreateThumbFromParent(false);
                vc5Var.H(null, a, a2, true);
                ie5Var.c = null;
                ie5Var.b = null;
                am.Y3(xe5Var.F1);
                ie5Var.a(1.0f);
                break;
            case 2:
                vb vbVar = ((le5) obj).g;
                if (vbVar != null) {
                    vbVar.invalidate();
                    break;
                }
                break;
            case 3:
                ((ze5) obj).invalidate();
                break;
            case 4:
                jf5 jf5Var = (jf5) obj;
                GroupCallMessage groupCallMessage = jf5Var.I;
                if (groupCallMessage != null) {
                    jf5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    jf5Var.b.a(jf5Var.I.isSendError(), true);
                    break;
                }
                break;
            case 5:
                ((yf5) obj).requestLayout();
                break;
            case 6:
                ((fg5) obj).h(true);
                break;
            case 7:
                og5 og5Var = (og5) obj;
                int i = og5.W;
                pg5 pg5Var = og5Var.V;
                mg5 mg5Var = pg5Var.b;
                if (mg5Var != null) {
                    if (mg5Var.a.contains(og5Var) || pg5Var.b.c.contains(og5Var)) {
                        pg5Var.b.i(false);
                        break;
                    }
                }
                break;
            case 8:
                zg5 zg5Var = (zg5) obj;
                zg5Var.Q0 = null;
                zg5Var.setVisibleParticipant(true);
                break;
            case 9:
                ji5 ji5Var = (ji5) obj;
                ji5Var.x = null;
                ji5Var.y = null;
                ji5Var.E = null;
                ji5Var.F = null;
                ji5Var.H = null;
                ji5Var.G = null;
                ji5Var.I = 0.0d;
                ji5Var.f0(false, true);
                ji5Var.d.n(null, null, ji5Var.r, null);
                ji5Var.f.setAnimation(ji5Var.Q);
                ji5Var.Q.I(0);
                break;
            case 10:
                ku2.u(null, 2131749108, m41.b0(((ui5) obj).c), R.raw.done, 36);
                break;
            case 11:
                hl3 hl3Var = ((t4a) ((qk5) obj)).f0;
                if (!hl3Var.x0.canScrollVertically(-1)) {
                    hl3Var.w0.g1(0, 0);
                    break;
                }
                break;
            case 12:
                ((ul5) obj).b.a();
                break;
            case 13:
                ln0 ln0Var = (ln0) obj;
                Utilities.g.b(new qi4((Object) ln0Var, (Object) new ArrayList(((am5) ln0Var.c).f), (Object) ((am5) ln0Var.c).r, (byte) 22));
                break;
            case 14:
                ((dd3) obj).u();
                break;
            case 15:
                ((HttpGetFileTask) obj).lambda$doInBackground$1();
                break;
            case 16:
                ((p73) obj).requestLayout();
                break;
            case 17:
                ((us5) ((tk) obj).b).e(null);
                break;
            case 18:
                ((ImageReceiver) obj).invalidate();
                break;
            case 19:
                qu5 qu5Var = (qu5) obj;
                ca9 ca9Var = qu5Var.l1;
                if (qu5Var.n1) {
                    ca9Var.getAnimatedDrawable().G(0);
                    ca9Var.setAnimation(qu5Var.o1);
                    ca9Var.d();
                    break;
                }
                break;
            case 20:
                kx5 kx5Var = (kx5) obj;
                jx5 jx5Var2 = kx5Var.J;
                int i2 = jwb.d6;
                int x0 = jwb.x0(null, i2, false);
                int i3 = jx5.E;
                jx5Var2.a(R.drawable.intro_powerful_mask, 17, x0, true);
                kx5Var.J.c();
                jx5 jx5Var3 = kx5Var.J;
                jx5Var3.b(jx5Var3.w, 23, true);
                kx5Var.J.d();
                Intro.a(jwb.x0(null, i2, false));
                break;
            case 21:
                long currentTimeMillis = System.currentTimeMillis();
                kx5 kx5Var2 = (kx5) ((ix5) obj).b;
                Intro.setPage(kx5Var2.I);
                Intro.setDate((currentTimeMillis - kx5Var2.K) / 1000.0f);
                Intro.onDrawFrame(0);
                jx5 jx5Var4 = kx5Var2.J;
                if (jx5Var4 != null && jx5Var4.isAlive() && (eGLDisplay = (jx5Var = kx5Var2.J).c) != null && (eGLSurface = jx5Var.f) != null) {
                    try {
                        jx5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 22:
                kx5 kx5Var3 = (kx5) ((xv0) obj).c;
                kx5Var3.presentFragment(new nn6(), true);
                kx5Var3.N = true;
                break;
            case 23:
                ((jx5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 24:
                tx5 tx5Var = (tx5) obj;
                tx5Var.f.e.smoothScrollTo(0, tx5Var.getHeight());
                break;
            case 25:
                ((VideoFrame.I420Buffer) obj).release();
                break;
            case 26:
                ym4 ym4Var = (ym4) obj;
                g36 g36Var = (g36) ym4Var.c;
                if (g36Var != g36.b) {
                    if (g36Var == g36.c) {
                        ym4Var.a(g36.d, true);
                        break;
                    }
                } else {
                    ym4Var.a(g36.a, true);
                    break;
                }
                break;
            case 27:
                z36 z36Var = ((vj8) obj).A1;
                if (z36Var != null) {
                    z36Var.D0();
                    break;
                }
                break;
            case 28:
                ((u11) obj).b();
                break;
            default:
                ((h76) obj).a.B0.setVisibility(8);
                break;
        }
    }
}
