// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ah6 implements mo8 {
    public static ah6 H;
    public po8 a;
    public wg6 b;
    public lmb c;
    public zg6 d;
    public no8 e;
    public ch6 f;
    public xg6 h;
    public VideoSink n;
    public o1a r;
    public boolean s;
    public final yg6 w = new yg6(this, 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(wg6 wg6Var) {
        po8 po8Var;
        ah6 ah6Var = H;
        return (wg6Var == null || ah6Var == null || ah6Var.b != wg6Var || (po8Var = ah6Var.a) == null || !po8Var.f() || ah6Var.a.c == 0) ? false : true;
    }

    @Override // mo8
    public final void B(Rect rect) {
        rect.setEmpty();
    }

    @Override // mo8
    public final View C(LaunchActivity launchActivity) {
        wg6 wg6Var = this.b;
        return new xg6(launchActivity, wg6Var != null ? wg6Var.e : t9f.w0);
    }

    @Override // mo8
    public final void D(View view) {
        if (view == this.h) {
            zg6 zg6Var = this.d;
            if (zg6Var != null) {
                zg6Var.a = null;
            }
            this.h = null;
        }
        xg6 xg6Var = (xg6) view;
        ble bleVar = xg6Var.c;
        if (bleVar != null) {
            bleVar.e();
        }
        xg6Var.y = false;
        xg6Var.f(false, false);
    }

    @Override // mo8
    public final boolean E() {
        return false;
    }

    @Override // mo8
    public final void F(View view) {
        xg6 xg6Var;
        wg6 wg6Var = this.b;
        if (wg6Var == null || view != (xg6Var = this.h)) {
            return;
        }
        if (wg6Var instanceof m0a) {
            this.r = ((m0a) wg6Var).X;
            this.s = true;
            xg6Var.a(wg6Var);
        } else {
            g0a g0aVar = (g0a) wg6Var;
            this.n = g0aVar.e0;
            f().a = this.h.getSink();
            g0aVar.L(f());
        }
        this.b.F(1.0f);
        e(true);
    }

    @Override // mo8
    public final View G() {
        return null;
    }

    @Override // mo8
    public final boolean H() {
        wg6 wg6Var;
        lmb lmbVar = this.c;
        return (lmbVar == null || lmbVar.K0 || (wg6Var = this.b) == null || lmbVar.E0 != wg6Var) ? false : true;
    }

    @Override // mo8
    public final void I(qo8 qo8Var) {
        wg6 wg6Var = this.b;
        if (wg6Var == null) {
            return;
        }
        if (wg6Var instanceof m0a) {
            m0a m0aVar = (m0a) wg6Var;
            this.r = m0aVar.X;
            this.s = true;
            ch6 ch6Var = new ch6(qo8Var);
            this.f = ch6Var;
            m0aVar.L(ch6Var);
            return;
        }
        g0a g0aVar = (g0a) wg6Var;
        this.e = new no8(qo8Var);
        f().a = this.e;
        this.n = g0aVar.e0;
        g0aVar.L(f());
    }

    @Override // mo8
    public final int J() {
        return 0;
    }

    @Override // mo8
    public final int L() {
        int i;
        xg6 xg6Var;
        wg6 wg6Var = this.b;
        if (wg6Var instanceof m0a) {
            int i2 = ((m0a) wg6Var).Z;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        zg6 zg6Var = this.d;
        if (zg6Var != null && zg6Var.b > 0) {
            return this.d.b;
        }
        lmb lmbVar = this.c;
        ble bleVar = (lmbVar == null || (xg6Var = lmbVar.H0) == null) ? null : xg6Var.c;
        if (bleVar == null || (i = bleVar.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // mo8
    public final boolean P() {
        wg6 wg6Var = this.b;
        return (wg6Var == null || wg6Var.w) ? false : true;
    }

    @Override // mo8
    public final boolean Q() {
        return true;
    }

    @Override // mo8
    public final hq8 S() {
        return null;
    }

    @Override // mo8
    public final boolean T() {
        return false;
    }

    @Override // mo8
    public final void U() {
        VideoSink videoSink;
        this.y = false;
        wg6 wg6Var = this.b;
        lmb lmbVar = this.c;
        boolean z = (this.h == null && this.n == null && !this.s) ? false : true;
        this.a = null;
        c(null);
        zg6 zg6Var = this.d;
        if (zg6Var != null) {
            zg6Var.a = null;
        }
        no8 no8Var = this.e;
        if (no8Var != null) {
            no8Var.a();
            this.e = null;
        }
        if (!z || lmbVar == null) {
            this.c = null;
            if (wg6Var != null && !wg6Var.w && (lmbVar == null || lmbVar.E0 != wg6Var)) {
                if (wg6Var.n || wg6Var == wg6.Q) {
                    wg6Var.d();
                } else {
                    wg6Var.h();
                }
            }
            ch6 ch6Var = this.f;
            if (ch6Var != null) {
                qo8 qo8Var = ch6Var.a;
                SurfaceTexture surfaceTexture = qo8Var.a;
                qo8Var.a = null;
                this.f = null;
                ch6Var.c(surfaceTexture);
                return;
            }
            return;
        }
        e(false);
        if ((wg6Var instanceof g0a) && (videoSink = this.n) != null) {
            ((g0a) wg6Var).L(videoSink);
        }
        if ((wg6Var instanceof m0a) && this.s) {
            ((m0a) wg6Var).L(this.r);
        }
        this.n = null;
        this.r = null;
        this.s = false;
        ch6 ch6Var2 = this.f;
        if (ch6Var2 != null) {
            qo8 qo8Var2 = ch6Var2.a;
            SurfaceTexture surfaceTexture2 = qo8Var2.a;
            qo8Var2.a = null;
            this.f = null;
            ch6Var2.c(surfaceTexture2);
        }
        this.c = null;
        lmbVar.o(false);
    }

    @Override // mo8
    public final void X(View view) {
        this.h = (xg6) view;
    }

    @Override // mo8
    public final void Y() {
        LaunchActivity launchActivity;
        wg6 wg6Var = this.b;
        if (wg6Var != null) {
            int i = wg6Var.e;
            if (!wg6Var.w) {
                if (i != t9f.w0 && (launchActivity = LaunchActivity.N1) != null) {
                    launchActivity.P0(i);
                }
                e T = LaunchActivity.T();
                TL_stories.StoryItem t = mk7.w1(i).S1().t(wg6Var.c, wg6Var.b);
                if (t == null) {
                    t = wg6Var.a;
                }
                if (T != null && t != null && T.getContext() != null) {
                    T.getOrCreateStoryViewer().E(i, T.getContext(), t, null);
                    return;
                }
                po8 po8Var = this.a;
                if (po8Var != null) {
                    po8Var.b();
                    return;
                }
                return;
            }
        }
        po8 po8Var2 = this.a;
        if (po8Var2 != null) {
            po8Var2.b();
        }
    }

    @Override // mo8
    public final int a0() {
        int i;
        xg6 xg6Var;
        wg6 wg6Var = this.b;
        if (wg6Var instanceof m0a) {
            int i2 = ((m0a) wg6Var).a0;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        zg6 zg6Var = this.d;
        if (zg6Var != null && zg6Var.c > 0) {
            return this.d.c;
        }
        lmb lmbVar = this.c;
        ble bleVar = (lmbVar == null || (xg6Var = lmbVar.H0) == null) ? null : xg6Var.c;
        if (bleVar == null || (i = bleVar.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // mo8
    public final void b() {
        if (this.y) {
            return;
        }
        this.y = true;
        wg6 wg6Var = this.b;
        if (wg6Var != null) {
            wg6Var.F(0.0f);
        }
    }

    @Override // mo8
    public final sy9 b0() {
        return null;
    }

    public final void c(wg6 wg6Var) {
        wg6 wg6Var2 = this.b;
        if (wg6Var2 != wg6Var) {
            if (wg6Var2 instanceof m0a) {
                ((m0a) wg6Var2).b0 = null;
            }
            this.b = wg6Var;
            if (wg6Var instanceof m0a) {
                ((m0a) wg6Var).b0 = new yg6(this, (byte) 0);
            }
        }
    }

    @Override // mo8
    public final float d0() {
        return 0.0f;
    }

    public final void e(boolean z) {
        zlb zlbVar;
        lmb lmbVar = this.c;
        if (lmbVar == null || (zlbVar = lmbVar.s) == null) {
            return;
        }
        zlbVar.setVisibility(z ? 8 : 0);
    }

    public final zg6 f() {
        zg6 zg6Var = this.d;
        if (zg6Var != null) {
            return zg6Var;
        }
        zg6 zg6Var2 = new zg6(this);
        this.d = zg6Var2;
        return zg6Var2;
    }

    @Override // mo8
    public final boolean g() {
        return !this.y;
    }

    @Override // mo8
    public final long getDuration() {
        return 0L;
    }

    @Override // mo8
    public final void i() {
        if (this.y) {
            this.y = false;
            wg6 wg6Var = this.b;
            if (wg6Var != null) {
                wg6Var.F(1.0f);
            }
        }
    }

    @Override // mo8
    public final boolean j0() {
        return false;
    }

    @Override // mo8
    public final long k() {
        return 0L;
    }

    @Override // mo8
    public final boolean k0() {
        return true;
    }

    @Override // mo8
    public final void l(View view) {
        VideoSink videoSink;
        e(false);
        if (view == this.h) {
            zg6 zg6Var = this.d;
            if (zg6Var != null) {
                zg6Var.a = null;
            }
            wg6 wg6Var = this.b;
            if ((wg6Var instanceof g0a) && (videoSink = this.n) != null) {
                ((g0a) wg6Var).L(videoSink);
            }
            wg6 wg6Var2 = this.b;
            if ((wg6Var2 instanceof m0a) && this.s) {
                ((m0a) wg6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override // mo8
    public final boolean l0() {
        return false;
    }

    @Override // mo8
    public final int q() {
        return 0;
    }

    @Override // mo8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            wg6 wg6Var = this.b;
            if ((wg6Var instanceof m0a) && this.s) {
                ((m0a) wg6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            ch6 ch6Var = this.f;
            this.f = null;
            if (ch6Var != null) {
                ch6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        no8 no8Var = this.e;
        this.e = null;
        zg6 zg6Var = this.d;
        if (zg6Var != null) {
            zg6Var.a = null;
        }
        wg6 wg6Var2 = this.b;
        if ((wg6Var2 instanceof g0a) && (videoSink = this.n) != null) {
            ((g0a) wg6Var2).L(videoSink);
        }
        this.n = null;
        if (no8Var != null) {
            no8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // mo8
    public final boolean s() {
        return false;
    }

    @Override // mo8
    public final boolean u() {
        return true;
    }

    @Override // mo8
    public final boolean x(boolean z, float f, e9a e9aVar) {
        return false;
    }

    @Override // mo8
    public final boolean z() {
        return false;
    }

    @Override // mo8
    public final void K() {
    }

    @Override // mo8
    public final void N(float f) {
    }

    @Override // mo8
    public final void d(long j) {
    }

    @Override // mo8
    public final void m0(int i) {
    }

    @Override // mo8
    public final void g0(int i, ArrayList arrayList) {
    }

    @Override // mo8
    public final void i0(Canvas canvas, int i, int i2) {
    }
}
