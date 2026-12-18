// default package

import android.os.Looper;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ff5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n36 n36Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((mx7) obj).dismiss();
                break;
            case 1:
                qg5 qg5Var = (qg5) obj;
                qg5Var.b.k3.O(true);
                qg5Var.g0(true);
                break;
            case 2:
                zg5 zg5Var = (zg5) obj;
                zg5Var.p = false;
                if (zg5Var.e != 0) {
                    zg5Var.n();
                    if (!zg5Var.q) {
                        if (zg5Var.e == 3) {
                            zg5Var.e();
                        } else {
                            zg5Var.d();
                        }
                        zg5Var.a.invalidate();
                        zg5Var.b.t();
                        break;
                    } else {
                        zg5Var.q = false;
                        zg5Var.c();
                        break;
                    }
                }
                break;
            case 3:
                bk5 bk5Var = (bk5) obj;
                rk5 rk5Var = bk5Var.f;
                oi5 oi5Var = rk5Var.k1;
                qy5 qy5Var = bk5Var.d;
                if (qy5Var != null) {
                    oi5Var.O0 = qy5Var;
                    oi5Var.u1 = null;
                    oi5Var.v1 = null;
                    bk5Var.d = null;
                }
                TLRPC.Chat M0 = ep7.s1(rk5Var.m1.a).M0(Long.valueOf(-bk5Var.e));
                qy5 a = qy5.a(0, M0);
                qy5 a2 = qy5.a(1, M0);
                if (qy5.e(bk5Var.b) == null) {
                    a2 = qy5.e(bk5Var.c);
                }
                oi5Var.setCreateThumbFromParent(false);
                oi5Var.H(null, a, a2, true);
                bk5Var.c = null;
                bk5Var.b = null;
                cm.Y3(rk5Var.I1);
                bk5Var.a(1.0f);
                break;
            case 4:
                wb wbVar = ((fk5) obj).g;
                if (wbVar != null) {
                    wbVar.invalidate();
                    break;
                }
                break;
            case 5:
                ((tk5) obj).invalidate();
                break;
            case 6:
                dl5 dl5Var = (dl5) obj;
                GroupCallMessage groupCallMessage = dl5Var.L;
                if (groupCallMessage != null) {
                    dl5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    dl5Var.b.a(dl5Var.L.isSendError(), true);
                    break;
                }
                break;
            case 7:
                ((rl5) obj).requestLayout();
                break;
            case 8:
                ((yl5) obj).h(true);
                break;
            case 9:
                hm5 hm5Var = (hm5) obj;
                int i = hm5.c0;
                im5 im5Var = hm5Var.b0;
                fm5 fm5Var = im5Var.b;
                if (fm5Var != null) {
                    if (fm5Var.a.contains(hm5Var) || im5Var.b.c.contains(hm5Var)) {
                        im5Var.b.i(false);
                        break;
                    }
                }
                break;
            case 10:
                sm5 sm5Var = (sm5) obj;
                sm5Var.T0 = null;
                sm5Var.setVisibleParticipant(true);
                break;
            case 11:
                co5 co5Var = (co5) obj;
                co5Var.x = null;
                co5Var.y = null;
                co5Var.H = null;
                co5Var.I = null;
                co5Var.K = null;
                co5Var.J = null;
                co5Var.L = 0.0d;
                co5Var.l0(false, true);
                co5Var.d.m(null, null, co5Var.r, null);
                co5Var.f.setAnimation(co5Var.T);
                co5Var.T.I(0);
                break;
            case 12:
                xv2.v(null, 2131749063, d51.b0(((mo5) obj).c), R.raw.done, 36);
                break;
            case 13:
                io3 io3Var = ((uda) ((iq5) obj)).i0;
                if (!io3Var.A0.canScrollVertically(-1)) {
                    io3Var.z0.g1(0, 0);
                    break;
                }
                break;
            case 14:
                ((mr5) obj).b.a();
                break;
            case 15:
                co0 co0Var = (co0) obj;
                Utilities.g.b(new dn4((Object) co0Var, (Object) new ArrayList(((sr5) co0Var.c).f), (Object) ((sr5) co0Var.c).r, (byte) 22));
                break;
            case 16:
                ((hn4) obj).R0();
                break;
            case 17:
                ((HttpGetFileTask) obj).lambda$doInBackground$1();
                break;
            case 18:
                ((g93) obj).requestLayout();
                break;
            case 19:
                ((py5) ((vk) obj).b).e(null);
                break;
            case 20:
                j06 j06Var = (j06) obj;
                ei9 ei9Var = j06Var.o1;
                if (j06Var.q1) {
                    ei9Var.getAnimatedDrawable().G(0);
                    ei9Var.setAnimation(j06Var.r1);
                    ei9Var.d();
                    break;
                }
                break;
            case 21:
                o36 o36Var = (o36) obj;
                n36 n36Var2 = o36Var.M;
                int i2 = j6c.X5;
                int v0 = j6c.v0(null, i2, false);
                int i3 = n36.H;
                n36Var2.a(R.drawable.intro_powerful_mask, 17, v0, true);
                o36Var.M.c();
                n36 n36Var3 = o36Var.M;
                n36Var3.b(n36Var3.w, 23, true);
                o36Var.M.d();
                Intro.a(j6c.v0(null, i2, false));
                break;
            case 22:
                long currentTimeMillis = System.currentTimeMillis();
                o36 o36Var2 = (o36) ((m36) obj).b;
                Intro.setPage(o36Var2.L);
                Intro.setDate((currentTimeMillis - o36Var2.N) / 1000.0f);
                Intro.onDrawFrame(0);
                n36 n36Var4 = o36Var2.M;
                if (n36Var4 != null && n36Var4.isAlive() && (eGLDisplay = (n36Var = o36Var2.M).c) != null && (eGLSurface = n36Var.f) != null) {
                    try {
                        n36Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 23:
                o36 o36Var3 = (o36) ((lw0) obj).c;
                o36Var3.presentFragment(new ut6(), true);
                o36Var3.Q = true;
                break;
            case 24:
                ((n36) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 25:
                x36 x36Var = (x36) obj;
                x36Var.f.e.smoothScrollTo(0, x36Var.getHeight());
                break;
            case 26:
                ((VideoFrame.I420Buffer) obj).release();
                break;
            case 27:
                hr4 hr4Var = (hr4) obj;
                l96 l96Var = (l96) hr4Var.c;
                if (l96Var != l96.b) {
                    if (l96Var == l96.c) {
                        hr4Var.a(l96.d, true);
                        break;
                    }
                } else {
                    hr4Var.a(l96.a, true);
                    break;
                }
                break;
            case 28:
                ea6 ea6Var = ((sr8) obj).E1;
                if (ea6Var != null) {
                    ea6Var.D0();
                    break;
                }
                break;
            default:
                ((k21) obj).b();
                break;
        }
    }
}
