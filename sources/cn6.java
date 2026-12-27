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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class cn6 implements ev8 {
    public static cn6 H;
    public hv8 a;
    public ym6 b;
    public ewb c;
    public bn6 d;
    public fv8 e;
    public en6 f;
    public zm6 h;
    public VideoSink n;
    public k9a r;
    public boolean s;
    public final an6 w = new an6(this, 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(ym6 ym6Var) {
        hv8 hv8Var;
        cn6 cn6Var = H;
        return (ym6Var == null || cn6Var == null || cn6Var.b != ym6Var || (hv8Var = cn6Var.a) == null || !hv8Var.f() || cn6Var.a.c == 0) ? false : true;
    }

    @Override // ev8
    public final boolean A() {
        return false;
    }

    @Override // ev8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // ev8
    public final boolean E0() {
        return true;
    }

    @Override // ev8
    public final View F(LaunchActivity launchActivity) {
        ym6 ym6Var = this.b;
        return new zm6(launchActivity, ym6Var != null ? ym6Var.e : mfe.w0);
    }

    @Override // ev8
    public final boolean F0() {
        return false;
    }

    @Override // ev8
    public final void G(View view) {
        if (view == this.h) {
            bn6 bn6Var = this.d;
            if (bn6Var != null) {
                bn6Var.a = null;
            }
            this.h = null;
        }
        zm6 zm6Var = (zm6) view;
        rqd rqdVar = zm6Var.c;
        if (rqdVar != null) {
            rqdVar.e();
        }
        zm6Var.y = false;
        zm6Var.f(false, false);
    }

    @Override // ev8
    public final boolean H() {
        return false;
    }

    @Override // ev8
    public final void I(View view) {
        zm6 zm6Var;
        ym6 ym6Var = this.b;
        if (ym6Var == null || view != (zm6Var = this.h)) {
            return;
        }
        if (ym6Var instanceof e8a) {
            this.r = ((e8a) ym6Var).X;
            this.s = true;
            zm6Var.a(ym6Var);
        } else {
            x7a x7aVar = (x7a) ym6Var;
            this.n = x7aVar.e0;
            f().a = this.h.getSink();
            x7aVar.L(f());
        }
        this.b.F(1.0f);
        e(true);
    }

    @Override // ev8
    public final View J() {
        return null;
    }

    @Override // ev8
    public final boolean L() {
        ym6 ym6Var;
        ewb ewbVar = this.c;
        return (ewbVar == null || ewbVar.K0 || (ym6Var = this.b) == null || ewbVar.E0 != ym6Var) ? false : true;
    }

    @Override // ev8
    public final void M(iv8 iv8Var) {
        ym6 ym6Var = this.b;
        if (ym6Var == null) {
            return;
        }
        if (ym6Var instanceof e8a) {
            e8a e8aVar = (e8a) ym6Var;
            this.r = e8aVar.X;
            this.s = true;
            en6 en6Var = new en6(iv8Var);
            this.f = en6Var;
            e8aVar.L(en6Var);
            return;
        }
        x7a x7aVar = (x7a) ym6Var;
        this.e = new fv8(iv8Var);
        f().a = this.e;
        this.n = x7aVar.e0;
        x7aVar.L(f());
    }

    @Override // ev8
    public final int N() {
        return 0;
    }

    @Override // ev8
    public final int R() {
        int i;
        zm6 zm6Var;
        ym6 ym6Var = this.b;
        if (ym6Var instanceof e8a) {
            int i2 = ((e8a) ym6Var).Z;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        bn6 bn6Var = this.d;
        if (bn6Var != null && bn6Var.b > 0) {
            return this.d.b;
        }
        ewb ewbVar = this.c;
        rqd rqdVar = (ewbVar == null || (zm6Var = ewbVar.H0) == null) ? null : zm6Var.c;
        if (rqdVar == null || (i = rqdVar.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // ev8
    public final boolean U() {
        ym6 ym6Var = this.b;
        return (ym6Var == null || ym6Var.w) ? false : true;
    }

    @Override // ev8
    public final boolean V() {
        return true;
    }

    @Override // ev8
    public final zw8 X() {
        return null;
    }

    @Override // ev8
    public final boolean a0() {
        return false;
    }

    @Override // ev8
    public final void b() {
        if (this.y) {
            return;
        }
        this.y = true;
        ym6 ym6Var = this.b;
        if (ym6Var != null) {
            ym6Var.F(0.0f);
        }
    }

    public final void d(ym6 ym6Var) {
        ym6 ym6Var2 = this.b;
        if (ym6Var2 != ym6Var) {
            if (ym6Var2 instanceof e8a) {
                ((e8a) ym6Var2).b0 = null;
            }
            this.b = ym6Var;
            if (ym6Var instanceof e8a) {
                ((e8a) ym6Var).b0 = new an6(this, (byte) 0);
            }
        }
    }

    public final void e(boolean z) {
        svb svbVar;
        ewb ewbVar = this.c;
        if (ewbVar == null || (svbVar = ewbVar.s) == null) {
            return;
        }
        svbVar.setVisibility(z ? 8 : 0);
    }

    @Override // ev8
    public final void e0() {
        VideoSink videoSink;
        this.y = false;
        ym6 ym6Var = this.b;
        ewb ewbVar = this.c;
        boolean z = (this.h == null && this.n == null && !this.s) ? false : true;
        this.a = null;
        d(null);
        bn6 bn6Var = this.d;
        if (bn6Var != null) {
            bn6Var.a = null;
        }
        fv8 fv8Var = this.e;
        if (fv8Var != null) {
            fv8Var.a();
            this.e = null;
        }
        if (!z || ewbVar == null) {
            this.c = null;
            if (ym6Var != null && !ym6Var.w && (ewbVar == null || ewbVar.E0 != ym6Var)) {
                if (ym6Var.n || ym6Var == ym6.Q) {
                    ym6Var.d();
                } else {
                    ym6Var.h();
                }
            }
            en6 en6Var = this.f;
            if (en6Var != null) {
                iv8 iv8Var = en6Var.a;
                SurfaceTexture surfaceTexture = iv8Var.a;
                iv8Var.a = null;
                this.f = null;
                en6Var.c(surfaceTexture);
                return;
            }
            return;
        }
        e(false);
        if ((ym6Var instanceof x7a) && (videoSink = this.n) != null) {
            ((x7a) ym6Var).L(videoSink);
        }
        if ((ym6Var instanceof e8a) && this.s) {
            ((e8a) ym6Var).L(this.r);
        }
        this.n = null;
        this.r = null;
        this.s = false;
        en6 en6Var2 = this.f;
        if (en6Var2 != null) {
            iv8 iv8Var2 = en6Var2.a;
            SurfaceTexture surfaceTexture2 = iv8Var2.a;
            iv8Var2.a = null;
            this.f = null;
            en6Var2.c(surfaceTexture2);
        }
        this.c = null;
        ewbVar.o(false);
    }

    public final bn6 f() {
        bn6 bn6Var = this.d;
        if (bn6Var != null) {
            return bn6Var;
        }
        bn6 bn6Var2 = new bn6(this);
        this.d = bn6Var2;
        return bn6Var2;
    }

    @Override // ev8
    public final boolean g() {
        return !this.y;
    }

    @Override // ev8
    public final long getDuration() {
        return 0L;
    }

    @Override // ev8
    public final void i() {
        if (this.y) {
            this.y = false;
            ym6 ym6Var = this.b;
            if (ym6Var != null) {
                ym6Var.F(1.0f);
            }
        }
    }

    @Override // ev8
    public final void i0(View view) {
        this.h = (zm6) view;
    }

    @Override // ev8
    public final long j() {
        return 0L;
    }

    @Override // ev8
    public final void m(View view) {
        VideoSink videoSink;
        e(false);
        if (view == this.h) {
            bn6 bn6Var = this.d;
            if (bn6Var != null) {
                bn6Var.a = null;
            }
            ym6 ym6Var = this.b;
            if ((ym6Var instanceof x7a) && (videoSink = this.n) != null) {
                ((x7a) ym6Var).L(videoSink);
            }
            ym6 ym6Var2 = this.b;
            if ((ym6Var2 instanceof e8a) && this.s) {
                ((e8a) ym6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override // ev8
    public final int p() {
        return 0;
    }

    @Override // ev8
    public final void p0() {
        LaunchActivity launchActivity;
        ym6 ym6Var = this.b;
        if (ym6Var != null) {
            int i = ym6Var.e;
            if (!ym6Var.w) {
                if (i != mfe.w0 && (launchActivity = LaunchActivity.N1) != null) {
                    launchActivity.P0(i);
                }
                e T = LaunchActivity.T();
                TL_stories.StoryItem t = kq7.w1(i).S1().t(ym6Var.c, ym6Var.b);
                if (t == null) {
                    t = ym6Var.a;
                }
                if (T != null && t != null && T.getContext() != null) {
                    T.getOrCreateStoryViewer().E(i, T.getContext(), t, null);
                    return;
                }
                hv8 hv8Var = this.a;
                if (hv8Var != null) {
                    hv8Var.b();
                    return;
                }
                return;
            }
        }
        hv8 hv8Var2 = this.a;
        if (hv8Var2 != null) {
            hv8Var2.b();
        }
    }

    @Override // ev8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            ym6 ym6Var = this.b;
            if ((ym6Var instanceof e8a) && this.s) {
                ((e8a) ym6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            en6 en6Var = this.f;
            this.f = null;
            if (en6Var != null) {
                en6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        fv8 fv8Var = this.e;
        this.e = null;
        bn6 bn6Var = this.d;
        if (bn6Var != null) {
            bn6Var.a = null;
        }
        ym6 ym6Var2 = this.b;
        if ((ym6Var2 instanceof x7a) && (videoSink = this.n) != null) {
            ((x7a) ym6Var2).L(videoSink);
        }
        this.n = null;
        if (fv8Var != null) {
            fv8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // ev8
    public final int q0() {
        int i;
        zm6 zm6Var;
        ym6 ym6Var = this.b;
        if (ym6Var instanceof e8a) {
            int i2 = ((e8a) ym6Var).a0;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        bn6 bn6Var = this.d;
        if (bn6Var != null && bn6Var.c > 0) {
            return this.d.c;
        }
        ewb ewbVar = this.c;
        rqd rqdVar = (ewbVar == null || (zm6Var = ewbVar.H0) == null) ? null : zm6Var.c;
        if (rqdVar == null || (i = rqdVar.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // ev8
    public final g6a s0() {
        return null;
    }

    @Override // ev8
    public final boolean t() {
        return false;
    }

    @Override // ev8
    public final float t0() {
        return 0.0f;
    }

    @Override // ev8
    public final boolean y() {
        return true;
    }

    @Override // ev8
    public final boolean y0() {
        return false;
    }

    @Override // ev8
    public final boolean z(boolean z, float f, dha dhaVar) {
        return false;
    }

    @Override // ev8
    public final void P() {
    }

    @Override // ev8
    public final void H0(int i) {
    }

    @Override // ev8
    public final void S(float f) {
    }

    @Override // ev8
    public final void c(long j) {
    }

    @Override // ev8
    public final void w0(int i, ArrayList arrayList) {
    }

    @Override // ev8
    public final void x0(Canvas canvas, int i, int i2) {
    }
}
