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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class an6 implements eu8 {
    public static an6 H;
    public hu8 a;
    public wm6 b;
    public gvb c;
    public zm6 d;
    public fu8 e;
    public cn6 f;
    public xm6 h;
    public VideoSink n;
    public l8a r;
    public boolean s;
    public final ym6 w = new ym6(this, 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(wm6 wm6Var) {
        hu8 hu8Var;
        an6 an6Var = H;
        return (wm6Var == null || an6Var == null || an6Var.b != wm6Var || (hu8Var = an6Var.a) == null || !hu8Var.f() || an6Var.a.c == 0) ? false : true;
    }

    @Override // eu8
    public final boolean A() {
        return false;
    }

    @Override // eu8
    public final boolean D0() {
        return true;
    }

    @Override // eu8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // eu8
    public final View F(LaunchActivity launchActivity) {
        wm6 wm6Var = this.b;
        return new xm6(launchActivity, wm6Var != null ? wm6Var.e : aee.w0);
    }

    @Override // eu8
    public final void G(View view) {
        if (view == this.h) {
            zm6 zm6Var = this.d;
            if (zm6Var != null) {
                zm6Var.a = null;
            }
            this.h = null;
        }
        xm6 xm6Var = (xm6) view;
        ipd ipdVar = xm6Var.c;
        if (ipdVar != null) {
            ipdVar.e();
        }
        xm6Var.y = false;
        xm6Var.f(false, false);
    }

    @Override // eu8
    public final boolean G0() {
        return false;
    }

    @Override // eu8
    public final boolean H() {
        return false;
    }

    @Override // eu8
    public final void I(View view) {
        xm6 xm6Var;
        wm6 wm6Var = this.b;
        if (wm6Var == null || view != (xm6Var = this.h)) {
            return;
        }
        if (wm6Var instanceof f7a) {
            this.r = ((f7a) wm6Var).X;
            this.s = true;
            xm6Var.a(wm6Var);
        } else {
            y6a y6aVar = (y6a) wm6Var;
            this.n = y6aVar.e0;
            f().a = this.h.getSink();
            y6aVar.L(f());
        }
        this.b.F(1.0f);
        e(true);
    }

    @Override // eu8
    public final View J() {
        return null;
    }

    @Override // eu8
    public final boolean L() {
        wm6 wm6Var;
        gvb gvbVar = this.c;
        return (gvbVar == null || gvbVar.K0 || (wm6Var = this.b) == null || gvbVar.E0 != wm6Var) ? false : true;
    }

    @Override // eu8
    public final void M(iu8 iu8Var) {
        wm6 wm6Var = this.b;
        if (wm6Var == null) {
            return;
        }
        if (wm6Var instanceof f7a) {
            f7a f7aVar = (f7a) wm6Var;
            this.r = f7aVar.X;
            this.s = true;
            cn6 cn6Var = new cn6(iu8Var);
            this.f = cn6Var;
            f7aVar.L(cn6Var);
            return;
        }
        y6a y6aVar = (y6a) wm6Var;
        this.e = new fu8(iu8Var);
        f().a = this.e;
        this.n = y6aVar.e0;
        y6aVar.L(f());
    }

    @Override // eu8
    public final int N() {
        return 0;
    }

    @Override // eu8
    public final int R() {
        int i;
        xm6 xm6Var;
        wm6 wm6Var = this.b;
        if (wm6Var instanceof f7a) {
            int i2 = ((f7a) wm6Var).Z;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        zm6 zm6Var = this.d;
        if (zm6Var != null && zm6Var.b > 0) {
            return this.d.b;
        }
        gvb gvbVar = this.c;
        ipd ipdVar = (gvbVar == null || (xm6Var = gvbVar.H0) == null) ? null : xm6Var.c;
        if (ipdVar == null || (i = ipdVar.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // eu8
    public final boolean U() {
        wm6 wm6Var = this.b;
        return (wm6Var == null || wm6Var.w) ? false : true;
    }

    @Override // eu8
    public final boolean V() {
        return true;
    }

    @Override // eu8
    public final zv8 X() {
        return null;
    }

    @Override // eu8
    public final boolean a0() {
        return false;
    }

    @Override // eu8
    public final void b() {
        if (this.y) {
            return;
        }
        this.y = true;
        wm6 wm6Var = this.b;
        if (wm6Var != null) {
            wm6Var.F(0.0f);
        }
    }

    public final void d(wm6 wm6Var) {
        wm6 wm6Var2 = this.b;
        if (wm6Var2 != wm6Var) {
            if (wm6Var2 instanceof f7a) {
                ((f7a) wm6Var2).b0 = null;
            }
            this.b = wm6Var;
            if (wm6Var instanceof f7a) {
                ((f7a) wm6Var).b0 = new ym6(this, (byte) 0);
            }
        }
    }

    public final void e(boolean z) {
        uub uubVar;
        gvb gvbVar = this.c;
        if (gvbVar == null || (uubVar = gvbVar.s) == null) {
            return;
        }
        uubVar.setVisibility(z ? 8 : 0);
    }

    @Override // eu8
    public final void e0() {
        VideoSink videoSink;
        this.y = false;
        wm6 wm6Var = this.b;
        gvb gvbVar = this.c;
        boolean z = (this.h == null && this.n == null && !this.s) ? false : true;
        this.a = null;
        d(null);
        zm6 zm6Var = this.d;
        if (zm6Var != null) {
            zm6Var.a = null;
        }
        fu8 fu8Var = this.e;
        if (fu8Var != null) {
            fu8Var.a();
            this.e = null;
        }
        if (!z || gvbVar == null) {
            this.c = null;
            if (wm6Var != null && !wm6Var.w && (gvbVar == null || gvbVar.E0 != wm6Var)) {
                if (wm6Var.n || wm6Var == wm6.Q) {
                    wm6Var.d();
                } else {
                    wm6Var.h();
                }
            }
            cn6 cn6Var = this.f;
            if (cn6Var != null) {
                iu8 iu8Var = cn6Var.a;
                SurfaceTexture surfaceTexture = iu8Var.a;
                iu8Var.a = null;
                this.f = null;
                cn6Var.c(surfaceTexture);
                return;
            }
            return;
        }
        e(false);
        if ((wm6Var instanceof y6a) && (videoSink = this.n) != null) {
            ((y6a) wm6Var).L(videoSink);
        }
        if ((wm6Var instanceof f7a) && this.s) {
            ((f7a) wm6Var).L(this.r);
        }
        this.n = null;
        this.r = null;
        this.s = false;
        cn6 cn6Var2 = this.f;
        if (cn6Var2 != null) {
            iu8 iu8Var2 = cn6Var2.a;
            SurfaceTexture surfaceTexture2 = iu8Var2.a;
            iu8Var2.a = null;
            this.f = null;
            cn6Var2.c(surfaceTexture2);
        }
        this.c = null;
        gvbVar.o(false);
    }

    public final zm6 f() {
        zm6 zm6Var = this.d;
        if (zm6Var != null) {
            return zm6Var;
        }
        zm6 zm6Var2 = new zm6(this);
        this.d = zm6Var2;
        return zm6Var2;
    }

    @Override // eu8
    public final boolean g() {
        return !this.y;
    }

    @Override // eu8
    public final long getDuration() {
        return 0L;
    }

    @Override // eu8
    public final void i() {
        if (this.y) {
            this.y = false;
            wm6 wm6Var = this.b;
            if (wm6Var != null) {
                wm6Var.F(1.0f);
            }
        }
    }

    @Override // eu8
    public final void i0(View view) {
        this.h = (xm6) view;
    }

    @Override // eu8
    public final long j() {
        return 0L;
    }

    @Override // eu8
    public final void m(View view) {
        VideoSink videoSink;
        e(false);
        if (view == this.h) {
            zm6 zm6Var = this.d;
            if (zm6Var != null) {
                zm6Var.a = null;
            }
            wm6 wm6Var = this.b;
            if ((wm6Var instanceof y6a) && (videoSink = this.n) != null) {
                ((y6a) wm6Var).L(videoSink);
            }
            wm6 wm6Var2 = this.b;
            if ((wm6Var2 instanceof f7a) && this.s) {
                ((f7a) wm6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override // eu8
    public final int p() {
        return 0;
    }

    @Override // eu8
    public final void p0() {
        LaunchActivity launchActivity;
        wm6 wm6Var = this.b;
        if (wm6Var != null) {
            int i = wm6Var.e;
            if (!wm6Var.w) {
                if (i != aee.w0 && (launchActivity = LaunchActivity.N1) != null) {
                    launchActivity.P0(i);
                }
                e T = LaunchActivity.T();
                TL_stories.StoryItem t = wp7.w1(i).S1().t(wm6Var.c, wm6Var.b);
                if (t == null) {
                    t = wm6Var.a;
                }
                if (T != null && t != null && T.getContext() != null) {
                    T.getOrCreateStoryViewer().E(i, T.getContext(), t, null);
                    return;
                }
                hu8 hu8Var = this.a;
                if (hu8Var != null) {
                    hu8Var.b();
                    return;
                }
                return;
            }
        }
        hu8 hu8Var2 = this.a;
        if (hu8Var2 != null) {
            hu8Var2.b();
        }
    }

    @Override // eu8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            wm6 wm6Var = this.b;
            if ((wm6Var instanceof f7a) && this.s) {
                ((f7a) wm6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            cn6 cn6Var = this.f;
            this.f = null;
            if (cn6Var != null) {
                cn6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        fu8 fu8Var = this.e;
        this.e = null;
        zm6 zm6Var = this.d;
        if (zm6Var != null) {
            zm6Var.a = null;
        }
        wm6 wm6Var2 = this.b;
        if ((wm6Var2 instanceof y6a) && (videoSink = this.n) != null) {
            ((y6a) wm6Var2).L(videoSink);
        }
        this.n = null;
        if (fu8Var != null) {
            fu8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // eu8
    public final int q0() {
        int i;
        xm6 xm6Var;
        wm6 wm6Var = this.b;
        if (wm6Var instanceof f7a) {
            int i2 = ((f7a) wm6Var).a0;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        zm6 zm6Var = this.d;
        if (zm6Var != null && zm6Var.c > 0) {
            return this.d.c;
        }
        gvb gvbVar = this.c;
        ipd ipdVar = (gvbVar == null || (xm6Var = gvbVar.H0) == null) ? null : xm6Var.c;
        if (ipdVar == null || (i = ipdVar.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // eu8
    public final h5a r0() {
        return null;
    }

    @Override // eu8
    public final boolean t() {
        return false;
    }

    @Override // eu8
    public final float t0() {
        return 0.0f;
    }

    @Override // eu8
    public final boolean y() {
        return true;
    }

    @Override // eu8
    public final boolean z(boolean z, float f, ega egaVar) {
        return false;
    }

    @Override // eu8
    public final boolean z0() {
        return false;
    }

    @Override // eu8
    public final void P() {
    }

    @Override // eu8
    public final void H0(int i) {
    }

    @Override // eu8
    public final void S(float f) {
    }

    @Override // eu8
    public final void c(long j) {
    }

    @Override // eu8
    public final void w0(int i, ArrayList arrayList) {
    }

    @Override // eu8
    public final void x0(Canvas canvas, int i, int i2) {
    }
}
