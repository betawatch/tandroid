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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ih6 implements wo8 {
    public static ih6 E;
    public zo8 a;
    public eh6 b;
    public qob c;
    public hh6 d;
    public xo8 e;
    public kh6 f;
    public fh6 h;
    public VideoSink n;
    public j2a r;
    public boolean s;
    public final gh6 w = new gh6(this, 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(eh6 eh6Var) {
        zo8 zo8Var;
        ih6 ih6Var = E;
        return (eh6Var == null || ih6Var == null || ih6Var.b != eh6Var || (zo8Var = ih6Var.a) == null || !zo8Var.f() || ih6Var.a.c == 0) ? false : true;
    }

    @Override // wo8
    public final boolean C() {
        return true;
    }

    @Override // wo8
    public final boolean E(boolean z, float f, y9a y9aVar) {
        return false;
    }

    @Override // wo8
    public final boolean F() {
        return false;
    }

    @Override // wo8
    public final void H(Rect rect) {
        rect.setEmpty();
    }

    @Override // wo8
    public final View J(LaunchActivity launchActivity) {
        eh6 eh6Var = this.b;
        return new fh6(launchActivity, eh6Var != null ? eh6Var.e : znc.t0);
    }

    @Override // wo8
    public final void L(View view) {
        if (view == this.h) {
            hh6 hh6Var = this.d;
            if (hh6Var != null) {
                hh6Var.a = null;
            }
            this.h = null;
        }
        fh6 fh6Var = (fh6) view;
        qzb qzbVar = fh6Var.c;
        if (qzbVar != null) {
            qzbVar.e();
        }
        fh6Var.y = false;
        fh6Var.f(false, false);
    }

    @Override // wo8
    public final void M(View view) {
        fh6 fh6Var;
        eh6 eh6Var = this.b;
        if (eh6Var == null || view != (fh6Var = this.h)) {
            return;
        }
        if (eh6Var instanceof e1a) {
            this.r = ((e1a) eh6Var).U;
            this.s = true;
            fh6Var.a(eh6Var);
        } else {
            x0a x0aVar = (x0a) eh6Var;
            this.n = x0aVar.b0;
            f().a = this.h.getSink();
            x0aVar.L(f());
        }
        this.b.F(1.0f);
        e(true);
    }

    @Override // wo8
    public final View O() {
        return null;
    }

    @Override // wo8
    public final boolean P() {
        eh6 eh6Var;
        qob qobVar = this.c;
        return (qobVar == null || qobVar.H0 || (eh6Var = this.b) == null || qobVar.B0 != eh6Var) ? false : true;
    }

    @Override // wo8
    public final void R(ap8 ap8Var) {
        eh6 eh6Var = this.b;
        if (eh6Var == null) {
            return;
        }
        if (eh6Var instanceof e1a) {
            e1a e1aVar = (e1a) eh6Var;
            this.r = e1aVar.U;
            this.s = true;
            kh6 kh6Var = new kh6(ap8Var);
            this.f = kh6Var;
            e1aVar.L(kh6Var);
            return;
        }
        x0a x0aVar = (x0a) eh6Var;
        this.e = new xo8(ap8Var);
        f().a = this.e;
        this.n = x0aVar.b0;
        x0aVar.L(f());
    }

    @Override // wo8
    public final int S() {
        return 0;
    }

    @Override // wo8
    public final int X() {
        int i;
        fh6 fh6Var;
        eh6 eh6Var = this.b;
        if (eh6Var instanceof e1a) {
            int i2 = ((e1a) eh6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        hh6 hh6Var = this.d;
        if (hh6Var != null && hh6Var.b > 0) {
            return this.d.b;
        }
        qob qobVar = this.c;
        qzb qzbVar = (qobVar == null || (fh6Var = qobVar.E0) == null) ? null : fh6Var.c;
        if (qzbVar == null || (i = qzbVar.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // wo8
    public final boolean a0() {
        eh6 eh6Var = this.b;
        return (eh6Var == null || eh6Var.w) ? false : true;
    }

    public final void b(eh6 eh6Var) {
        eh6 eh6Var2 = this.b;
        if (eh6Var2 != eh6Var) {
            if (eh6Var2 instanceof e1a) {
                ((e1a) eh6Var2).Y = null;
            }
            this.b = eh6Var;
            if (eh6Var instanceof e1a) {
                ((e1a) eh6Var).Y = new gh6(this, (byte) 0);
            }
        }
    }

    @Override // wo8
    public final boolean b0() {
        return true;
    }

    @Override // wo8
    public final void c() {
        if (this.y) {
            return;
        }
        this.y = true;
        eh6 eh6Var = this.b;
        if (eh6Var != null) {
            eh6Var.F(0.0f);
        }
    }

    @Override // wo8
    public final qq8 d0() {
        return null;
    }

    public final void e(boolean z) {
        eob eobVar;
        qob qobVar = this.c;
        if (qobVar == null || (eobVar = qobVar.s) == null) {
            return;
        }
        eobVar.setVisibility(z ? 8 : 0);
    }

    public final hh6 f() {
        hh6 hh6Var = this.d;
        if (hh6Var != null) {
            return hh6Var;
        }
        hh6 hh6Var2 = new hh6(this);
        this.d = hh6Var2;
        return hh6Var2;
    }

    @Override // wo8
    public final boolean f0() {
        return false;
    }

    @Override // wo8
    public final void g0() {
        VideoSink videoSink;
        this.y = false;
        eh6 eh6Var = this.b;
        qob qobVar = this.c;
        boolean z = (this.h == null && this.n == null && !this.s) ? false : true;
        this.a = null;
        b(null);
        hh6 hh6Var = this.d;
        if (hh6Var != null) {
            hh6Var.a = null;
        }
        xo8 xo8Var = this.e;
        if (xo8Var != null) {
            xo8Var.a();
            this.e = null;
        }
        if (!z || qobVar == null) {
            this.c = null;
            if (eh6Var != null && !eh6Var.w && (qobVar == null || qobVar.B0 != eh6Var)) {
                if (eh6Var.n || eh6Var == eh6.N) {
                    eh6Var.d();
                } else {
                    eh6Var.h();
                }
            }
            kh6 kh6Var = this.f;
            if (kh6Var != null) {
                ap8 ap8Var = kh6Var.a;
                SurfaceTexture surfaceTexture = ap8Var.a;
                ap8Var.a = null;
                this.f = null;
                kh6Var.c(surfaceTexture);
                return;
            }
            return;
        }
        e(false);
        if ((eh6Var instanceof x0a) && (videoSink = this.n) != null) {
            ((x0a) eh6Var).L(videoSink);
        }
        if ((eh6Var instanceof e1a) && this.s) {
            ((e1a) eh6Var).L(this.r);
        }
        this.n = null;
        this.r = null;
        this.s = false;
        kh6 kh6Var2 = this.f;
        if (kh6Var2 != null) {
            ap8 ap8Var2 = kh6Var2.a;
            SurfaceTexture surfaceTexture2 = ap8Var2.a;
            ap8Var2.a = null;
            this.f = null;
            kh6Var2.c(surfaceTexture2);
        }
        this.c = null;
        qobVar.o(false);
    }

    @Override // wo8
    public final long getDuration() {
        return 0L;
    }

    @Override // wo8
    public final void h0(View view) {
        this.h = (fh6) view;
    }

    @Override // wo8
    public final boolean i() {
        return !this.y;
    }

    @Override // wo8
    public final void j() {
        if (this.y) {
            this.y = false;
            eh6 eh6Var = this.b;
            if (eh6Var != null) {
                eh6Var.F(1.0f);
            }
        }
    }

    @Override // wo8
    public final long k() {
        return 0L;
    }

    @Override // wo8
    public final void k0() {
        LaunchActivity launchActivity;
        eh6 eh6Var = this.b;
        if (eh6Var != null) {
            int i = eh6Var.e;
            if (!eh6Var.w) {
                if (i != znc.t0 && (launchActivity = LaunchActivity.L1) != null) {
                    launchActivity.P0(i);
                }
                e T = LaunchActivity.T();
                TL_stories.StoryItem t = pk7.u1(i).Q1().t(eh6Var.c, eh6Var.b);
                if (t == null) {
                    t = eh6Var.a;
                }
                if (T != null && t != null && T.getContext() != null) {
                    T.getOrCreateStoryViewer().E(i, T.getContext(), t, null);
                    return;
                }
                zo8 zo8Var = this.a;
                if (zo8Var != null) {
                    zo8Var.b();
                    return;
                }
                return;
            }
        }
        zo8 zo8Var2 = this.a;
        if (zo8Var2 != null) {
            zo8Var2.b();
        }
    }

    @Override // wo8
    public final void l(View view) {
        VideoSink videoSink;
        e(false);
        if (view == this.h) {
            hh6 hh6Var = this.d;
            if (hh6Var != null) {
                hh6Var.a = null;
            }
            eh6 eh6Var = this.b;
            if ((eh6Var instanceof x0a) && (videoSink = this.n) != null) {
                ((x0a) eh6Var).L(videoSink);
            }
            eh6 eh6Var2 = this.b;
            if ((eh6Var2 instanceof e1a) && this.s) {
                ((e1a) eh6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override // wo8
    public final int n() {
        return 0;
    }

    @Override // wo8
    public final int n0() {
        int i;
        fh6 fh6Var;
        eh6 eh6Var = this.b;
        if (eh6Var instanceof e1a) {
            int i2 = ((e1a) eh6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        hh6 hh6Var = this.d;
        if (hh6Var != null && hh6Var.c > 0) {
            return this.d.c;
        }
        qob qobVar = this.c;
        qzb qzbVar = (qobVar == null || (fh6Var = qobVar.E0) == null) ? null : fh6Var.c;
        if (qzbVar == null || (i = qzbVar.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // wo8
    public final float o0() {
        return 0.0f;
    }

    @Override // wo8
    public final void p(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            eh6 eh6Var = this.b;
            if ((eh6Var instanceof e1a) && this.s) {
                ((e1a) eh6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            kh6 kh6Var = this.f;
            this.f = null;
            if (kh6Var != null) {
                kh6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        xo8 xo8Var = this.e;
        this.e = null;
        hh6 hh6Var = this.d;
        if (hh6Var != null) {
            hh6Var.a = null;
        }
        eh6 eh6Var2 = this.b;
        if ((eh6Var2 instanceof x0a) && (videoSink = this.n) != null) {
            ((x0a) eh6Var2).L(videoSink);
        }
        this.n = null;
        if (xo8Var != null) {
            xo8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // wo8
    public final boolean t() {
        return false;
    }

    @Override // wo8
    public final boolean w0() {
        return true;
    }

    @Override // wo8
    public final boolean x0() {
        return false;
    }

    @Override // wo8
    public final void V() {
    }

    @Override // wo8
    public final void Y(float f) {
    }

    @Override // wo8
    public final void d(long j) {
    }

    @Override // wo8
    public final void z0(int i) {
    }

    @Override // wo8
    public final void q0(int i, ArrayList arrayList) {
    }

    @Override // wo8
    public final void s0(Canvas canvas, int i, int i2) {
    }
}
