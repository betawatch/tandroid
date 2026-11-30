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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class jc6 implements th8 {
    public static jc6 E;
    public wh8 a;
    public fc6 b;
    public jgb c;
    public ic6 d;
    public uh8 e;
    public lc6 f;
    public gc6 h;
    public VideoSink n;
    public iv9 r;
    public boolean s;
    public final hc6 w = new hc6(this, 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(fc6 fc6Var) {
        wh8 wh8Var;
        jc6 jc6Var = E;
        return (fc6Var == null || jc6Var == null || jc6Var.b != fc6Var || (wh8Var = jc6Var.a) == null || !wh8Var.f() || jc6Var.a.c == 0) ? false : true;
    }

    @Override // th8
    public final boolean D() {
        return true;
    }

    @Override // th8
    public final boolean F(boolean z, float f, u2a u2aVar) {
        return false;
    }

    @Override // th8
    public final boolean G() {
        return false;
    }

    @Override // th8
    public final void I(Rect rect) {
        rect.setEmpty();
    }

    @Override // th8
    public final View J(LaunchActivity launchActivity) {
        fc6 fc6Var = this.b;
        return new gc6(launchActivity, fc6Var != null ? fc6Var.e : wec.t0);
    }

    @Override // th8
    public final void K(View view) {
        if (view == this.h) {
            ic6 ic6Var = this.d;
            if (ic6Var != null) {
                ic6Var.a = null;
            }
            this.h = null;
        }
        gc6 gc6Var = (gc6) view;
        zqb zqbVar = gc6Var.c;
        if (zqbVar != null) {
            zqbVar.e();
        }
        gc6Var.y = false;
        gc6Var.f(false, false);
    }

    @Override // th8
    public final void M(View view) {
        gc6 gc6Var;
        fc6 fc6Var = this.b;
        if (fc6Var == null || view != (gc6Var = this.h)) {
            return;
        }
        if (fc6Var instanceof bu9) {
            this.r = ((bu9) fc6Var).U;
            this.s = true;
            gc6Var.a(fc6Var);
        } else {
            ut9 ut9Var = (ut9) fc6Var;
            this.n = ut9Var.b0;
            e().a = this.h.getSink();
            ut9Var.L(e());
        }
        this.b.F(1.0f);
        d(true);
    }

    @Override // th8
    public final View O() {
        return null;
    }

    @Override // th8
    public final boolean P() {
        fc6 fc6Var;
        jgb jgbVar = this.c;
        return (jgbVar == null || jgbVar.H0 || (fc6Var = this.b) == null || jgbVar.B0 != fc6Var) ? false : true;
    }

    @Override // th8
    public final void Q(xh8 xh8Var) {
        fc6 fc6Var = this.b;
        if (fc6Var == null) {
            return;
        }
        if (fc6Var instanceof bu9) {
            bu9 bu9Var = (bu9) fc6Var;
            this.r = bu9Var.U;
            this.s = true;
            lc6 lc6Var = new lc6(xh8Var);
            this.f = lc6Var;
            bu9Var.L(lc6Var);
            return;
        }
        ut9 ut9Var = (ut9) fc6Var;
        this.e = new uh8(xh8Var);
        e().a = this.e;
        this.n = ut9Var.b0;
        ut9Var.L(e());
    }

    @Override // th8
    public final int R() {
        return 0;
    }

    @Override // th8
    public final int T() {
        int i;
        gc6 gc6Var;
        fc6 fc6Var = this.b;
        if (fc6Var instanceof bu9) {
            int i2 = ((bu9) fc6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        ic6 ic6Var = this.d;
        if (ic6Var != null && ic6Var.b > 0) {
            return this.d.b;
        }
        jgb jgbVar = this.c;
        zqb zqbVar = (jgbVar == null || (gc6Var = jgbVar.E0) == null) ? null : gc6Var.c;
        if (zqbVar == null || (i = zqbVar.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // th8
    public final boolean W() {
        fc6 fc6Var = this.b;
        return (fc6Var == null || fc6Var.w) ? false : true;
    }

    @Override // th8
    public final boolean X() {
        return true;
    }

    @Override // th8
    public final nj8 Z() {
        return null;
    }

    @Override // th8
    public final void b() {
        if (this.y) {
            return;
        }
        this.y = true;
        fc6 fc6Var = this.b;
        if (fc6Var != null) {
            fc6Var.F(0.0f);
        }
    }

    @Override // th8
    public final boolean b0() {
        return false;
    }

    public final void c(fc6 fc6Var) {
        fc6 fc6Var2 = this.b;
        if (fc6Var2 != fc6Var) {
            if (fc6Var2 instanceof bu9) {
                ((bu9) fc6Var2).Y = null;
            }
            this.b = fc6Var;
            if (fc6Var instanceof bu9) {
                ((bu9) fc6Var).Y = new hc6(this, (byte) 0);
            }
        }
    }

    public final void d(boolean z) {
        xfb xfbVar;
        jgb jgbVar = this.c;
        if (jgbVar == null || (xfbVar = jgbVar.s) == null) {
            return;
        }
        xfbVar.setVisibility(z ? 8 : 0);
    }

    public final ic6 e() {
        ic6 ic6Var = this.d;
        if (ic6Var != null) {
            return ic6Var;
        }
        ic6 ic6Var2 = new ic6(this);
        this.d = ic6Var2;
        return ic6Var2;
    }

    @Override // th8
    public final void e0() {
        VideoSink videoSink;
        this.y = false;
        fc6 fc6Var = this.b;
        jgb jgbVar = this.c;
        boolean z = (this.h == null && this.n == null && !this.s) ? false : true;
        this.a = null;
        c(null);
        ic6 ic6Var = this.d;
        if (ic6Var != null) {
            ic6Var.a = null;
        }
        uh8 uh8Var = this.e;
        if (uh8Var != null) {
            uh8Var.a();
            this.e = null;
        }
        if (!z || jgbVar == null) {
            this.c = null;
            if (fc6Var != null && !fc6Var.w && (jgbVar == null || jgbVar.B0 != fc6Var)) {
                if (fc6Var.n || fc6Var == fc6.N) {
                    fc6Var.d();
                } else {
                    fc6Var.h();
                }
            }
            lc6 lc6Var = this.f;
            if (lc6Var != null) {
                xh8 xh8Var = lc6Var.a;
                SurfaceTexture surfaceTexture = xh8Var.a;
                xh8Var.a = null;
                this.f = null;
                lc6Var.c(surfaceTexture);
                return;
            }
            return;
        }
        d(false);
        if ((fc6Var instanceof ut9) && (videoSink = this.n) != null) {
            ((ut9) fc6Var).L(videoSink);
        }
        if ((fc6Var instanceof bu9) && this.s) {
            ((bu9) fc6Var).L(this.r);
        }
        this.n = null;
        this.r = null;
        this.s = false;
        lc6 lc6Var2 = this.f;
        if (lc6Var2 != null) {
            xh8 xh8Var2 = lc6Var2.a;
            SurfaceTexture surfaceTexture2 = xh8Var2.a;
            xh8Var2.a = null;
            this.f = null;
            lc6Var2.c(surfaceTexture2);
        }
        this.c = null;
        jgbVar.o(false);
    }

    @Override // th8
    public final long getDuration() {
        return 0L;
    }

    @Override // th8
    public final boolean i() {
        return !this.y;
    }

    @Override // th8
    public final void j() {
        if (this.y) {
            this.y = false;
            fc6 fc6Var = this.b;
            if (fc6Var != null) {
                fc6Var.F(1.0f);
            }
        }
    }

    @Override // th8
    public final long k() {
        return 0L;
    }

    @Override // th8
    public final void l(View view) {
        VideoSink videoSink;
        d(false);
        if (view == this.h) {
            ic6 ic6Var = this.d;
            if (ic6Var != null) {
                ic6Var.a = null;
            }
            fc6 fc6Var = this.b;
            if ((fc6Var instanceof ut9) && (videoSink = this.n) != null) {
                ((ut9) fc6Var).L(videoSink);
            }
            fc6 fc6Var2 = this.b;
            if ((fc6Var2 instanceof bu9) && this.s) {
                ((bu9) fc6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override // th8
    public final void m0(View view) {
        this.h = (gc6) view;
    }

    @Override // th8
    public final void n0() {
        LaunchActivity launchActivity;
        fc6 fc6Var = this.b;
        if (fc6Var != null) {
            int i = fc6Var.e;
            if (!fc6Var.w) {
                if (i != wec.t0 && (launchActivity = LaunchActivity.H1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = ef7.s1(i).O1().t(fc6Var.c, fc6Var.b);
                if (t == null) {
                    t = fc6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                wh8 wh8Var = this.a;
                if (wh8Var != null) {
                    wh8Var.b();
                    return;
                }
                return;
            }
        }
        wh8 wh8Var2 = this.a;
        if (wh8Var2 != null) {
            wh8Var2.b();
        }
    }

    @Override // th8
    public final int o0() {
        int i;
        gc6 gc6Var;
        fc6 fc6Var = this.b;
        if (fc6Var instanceof bu9) {
            int i2 = ((bu9) fc6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        ic6 ic6Var = this.d;
        if (ic6Var != null && ic6Var.c > 0) {
            return this.d.c;
        }
        jgb jgbVar = this.c;
        zqb zqbVar = (jgbVar == null || (gc6Var = jgbVar.E0) == null) ? null : gc6Var.c;
        if (zqbVar == null || (i = zqbVar.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // th8
    public final float p0() {
        return 0.0f;
    }

    @Override // th8
    public final int q() {
        return 0;
    }

    @Override // th8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            fc6 fc6Var = this.b;
            if ((fc6Var instanceof bu9) && this.s) {
                ((bu9) fc6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            lc6 lc6Var = this.f;
            this.f = null;
            if (lc6Var != null) {
                lc6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        uh8 uh8Var = this.e;
        this.e = null;
        ic6 ic6Var = this.d;
        if (ic6Var != null) {
            ic6Var.a = null;
        }
        fc6 fc6Var2 = this.b;
        if ((fc6Var2 instanceof ut9) && (videoSink = this.n) != null) {
            ((ut9) fc6Var2).L(videoSink);
        }
        this.n = null;
        if (uh8Var != null) {
            uh8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // th8
    public final boolean v() {
        return false;
    }

    @Override // th8
    public final boolean y0() {
        return true;
    }

    @Override // th8
    public final boolean z0() {
        return false;
    }

    @Override // th8
    public final void S() {
    }

    @Override // th8
    public final void B0(int i) {
    }

    @Override // th8
    public final void U(float f) {
    }

    @Override // th8
    public final void g(long j) {
    }

    @Override // th8
    public final void r0(int i, ArrayList arrayList) {
    }

    @Override // th8
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
