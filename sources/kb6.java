// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class kb6 implements yg8 {
    public static kb6 H;
    public bh8 a;
    public gb6 b;
    public v9b c;
    public jb6 d;
    public zg8 e;
    public mb6 f;
    public hb6 h;
    public VideoSink n;
    public hr9 r;
    public boolean s;
    public final ib6 w = new ib6(this, 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(gb6 gb6Var) {
        bh8 bh8Var;
        kb6 kb6Var = H;
        return (gb6Var == null || kb6Var == null || kb6Var.b != gb6Var || (bh8Var = kb6Var.a) == null || !bh8Var.f() || kb6Var.a.c == 0) ? false : true;
    }

    @Override // yg8
    public final void C(Rect rect) {
        rect.setEmpty();
    }

    @Override // yg8
    public final View D(LaunchActivity launchActivity) {
        gb6 gb6Var = this.b;
        return new hb6(launchActivity, gb6Var != null ? gb6Var.e : yhf.w0);
    }

    @Override // yg8
    public final void E(View view) {
        if (view == this.h) {
            jb6 jb6Var = this.d;
            if (jb6Var != null) {
                jb6Var.a = null;
            }
            this.h = null;
        }
        hb6 hb6Var = (hb6) view;
        hue hueVar = hb6Var.c;
        if (hueVar != null) {
            hueVar.e();
        }
        hb6Var.y = false;
        hb6Var.f(false, false);
    }

    @Override // yg8
    public final boolean F() {
        return false;
    }

    @Override // yg8
    public final void G(View view) {
        hb6 hb6Var;
        gb6 gb6Var = this.b;
        if (gb6Var == null || view != (hb6Var = this.h)) {
            return;
        }
        if (gb6Var instanceof fq9) {
            this.r = ((fq9) gb6Var).X;
            this.s = true;
            hb6Var.a(gb6Var);
        } else {
            zp9 zp9Var = (zp9) gb6Var;
            this.n = zp9Var.e0;
            e().a = this.h.getSink();
            zp9Var.L(e());
        }
        this.b.F(1.0f);
        d(true);
    }

    @Override // yg8
    public final View H() {
        return null;
    }

    @Override // yg8
    public final boolean K() {
        gb6 gb6Var;
        v9b v9bVar = this.c;
        return (v9bVar == null || v9bVar.K0 || (gb6Var = this.b) == null || v9bVar.E0 != gb6Var) ? false : true;
    }

    @Override // yg8
    public final void L(ch8 ch8Var) {
        gb6 gb6Var = this.b;
        if (gb6Var == null) {
            return;
        }
        if (gb6Var instanceof fq9) {
            fq9 fq9Var = (fq9) gb6Var;
            this.r = fq9Var.X;
            this.s = true;
            mb6 mb6Var = new mb6(ch8Var);
            this.f = mb6Var;
            fq9Var.L(mb6Var);
            return;
        }
        zp9 zp9Var = (zp9) gb6Var;
        this.e = new zg8(ch8Var);
        e().a = this.e;
        this.n = zp9Var.e0;
        zp9Var.L(e());
    }

    @Override // yg8
    public final int M() {
        return 0;
    }

    @Override // yg8
    public final int Q() {
        int i;
        hb6 hb6Var;
        gb6 gb6Var = this.b;
        if (gb6Var instanceof fq9) {
            int i2 = ((fq9) gb6Var).Z;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        jb6 jb6Var = this.d;
        if (jb6Var != null && jb6Var.b > 0) {
            return this.d.b;
        }
        v9b v9bVar = this.c;
        hue hueVar = (v9bVar == null || (hb6Var = v9bVar.H0) == null) ? null : hb6Var.c;
        if (hueVar == null || (i = hueVar.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // yg8
    public final boolean S() {
        gb6 gb6Var = this.b;
        return (gb6Var == null || gb6Var.w) ? false : true;
    }

    @Override // yg8
    public final boolean T() {
        return true;
    }

    @Override // yg8
    public final ti8 V() {
        return null;
    }

    @Override // yg8
    public final boolean W() {
        return false;
    }

    @Override // yg8
    public final void X() {
        VideoSink videoSink;
        this.y = false;
        gb6 gb6Var = this.b;
        v9b v9bVar = this.c;
        boolean z = (this.h == null && this.n == null && !this.s) ? false : true;
        this.a = null;
        c(null);
        jb6 jb6Var = this.d;
        if (jb6Var != null) {
            jb6Var.a = null;
        }
        zg8 zg8Var = this.e;
        if (zg8Var != null) {
            zg8Var.a();
            this.e = null;
        }
        if (!z || v9bVar == null) {
            this.c = null;
            if (gb6Var != null && !gb6Var.w && (v9bVar == null || v9bVar.E0 != gb6Var)) {
                if (gb6Var.n || gb6Var == gb6.Q) {
                    gb6Var.d();
                } else {
                    gb6Var.h();
                }
            }
            mb6 mb6Var = this.f;
            if (mb6Var != null) {
                ch8 ch8Var = mb6Var.a;
                SurfaceTexture surfaceTexture = ch8Var.a;
                ch8Var.a = null;
                this.f = null;
                mb6Var.c(surfaceTexture);
                return;
            }
            return;
        }
        d(false);
        if ((gb6Var instanceof zp9) && (videoSink = this.n) != null) {
            ((zp9) gb6Var).L(videoSink);
        }
        if ((gb6Var instanceof fq9) && this.s) {
            ((fq9) gb6Var).L(this.r);
        }
        this.n = null;
        this.r = null;
        this.s = false;
        mb6 mb6Var2 = this.f;
        if (mb6Var2 != null) {
            ch8 ch8Var2 = mb6Var2.a;
            SurfaceTexture surfaceTexture2 = ch8Var2.a;
            ch8Var2.a = null;
            this.f = null;
            mb6Var2.c(surfaceTexture2);
        }
        this.c = null;
        v9bVar.o(false);
    }

    @Override // yg8
    public final void a0(View view) {
        this.h = (hb6) view;
    }

    @Override // yg8
    public final void b() {
        if (this.y) {
            return;
        }
        this.y = true;
        gb6 gb6Var = this.b;
        if (gb6Var != null) {
            gb6Var.F(0.0f);
        }
    }

    public final void c(gb6 gb6Var) {
        gb6 gb6Var2 = this.b;
        if (gb6Var2 != gb6Var) {
            if (gb6Var2 instanceof fq9) {
                ((fq9) gb6Var2).b0 = null;
            }
            this.b = gb6Var;
            if (gb6Var instanceof fq9) {
                ((fq9) gb6Var).b0 = new ib6(this, (byte) 0);
            }
        }
    }

    public final void d(boolean z) {
        k9b k9bVar;
        v9b v9bVar = this.c;
        if (v9bVar == null || (k9bVar = v9bVar.s) == null) {
            return;
        }
        k9bVar.setVisibility(z ? 8 : 0);
    }

    public final jb6 e() {
        jb6 jb6Var = this.d;
        if (jb6Var != null) {
            return jb6Var;
        }
        jb6 jb6Var2 = new jb6(this);
        this.d = jb6Var2;
        return jb6Var2;
    }

    @Override // yg8
    public final void e0() {
        LaunchActivity launchActivity;
        gb6 gb6Var = this.b;
        if (gb6Var != null) {
            int i = gb6Var.e;
            if (!gb6Var.w) {
                if (i != yhf.w0 && (launchActivity = LaunchActivity.N1) != null) {
                    launchActivity.P0(i);
                }
                e T = LaunchActivity.T();
                i0d t = rd7.w1(i).S1().t(gb6Var.c, gb6Var.b);
                if (t == null) {
                    t = gb6Var.a;
                }
                if (T != null && t != null && T.getContext() != null) {
                    T.getOrCreateStoryViewer().E(i, T.getContext(), t, null);
                    return;
                }
                bh8 bh8Var = this.a;
                if (bh8Var != null) {
                    bh8Var.b();
                    return;
                }
                return;
            }
        }
        bh8 bh8Var2 = this.a;
        if (bh8Var2 != null) {
            bh8Var2.b();
        }
    }

    @Override // yg8
    public final int f0() {
        int i;
        hb6 hb6Var;
        gb6 gb6Var = this.b;
        if (gb6Var instanceof fq9) {
            int i2 = ((fq9) gb6Var).a0;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        jb6 jb6Var = this.d;
        if (jb6Var != null && jb6Var.c > 0) {
            return this.d.c;
        }
        v9b v9bVar = this.c;
        hue hueVar = (v9bVar == null || (hb6Var = v9bVar.H0) == null) ? null : hb6Var.c;
        if (hueVar == null || (i = hueVar.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // yg8
    public final ko9 g0() {
        return null;
    }

    @Override // yg8
    public final long getDuration() {
        return 0L;
    }

    @Override // yg8
    public final float h0() {
        return 0.0f;
    }

    @Override // yg8
    public final boolean j() {
        return !this.y;
    }

    @Override // yg8
    public final void k() {
        if (this.y) {
            this.y = false;
            gb6 gb6Var = this.b;
            if (gb6Var != null) {
                gb6Var.F(1.0f);
            }
        }
    }

    @Override // yg8
    public final long l() {
        return 0L;
    }

    @Override // yg8
    public final void p(View view) {
        VideoSink videoSink;
        d(false);
        if (view == this.h) {
            jb6 jb6Var = this.d;
            if (jb6Var != null) {
                jb6Var.a = null;
            }
            gb6 gb6Var = this.b;
            if ((gb6Var instanceof zp9) && (videoSink = this.n) != null) {
                ((zp9) gb6Var).L(videoSink);
            }
            gb6 gb6Var2 = this.b;
            if ((gb6Var2 instanceof fq9) && this.s) {
                ((fq9) gb6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override // yg8
    public final boolean p0() {
        return false;
    }

    @Override // yg8
    public final int r() {
        return 0;
    }

    @Override // yg8
    public final boolean r0() {
        return true;
    }

    @Override // yg8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            gb6 gb6Var = this.b;
            if ((gb6Var instanceof fq9) && this.s) {
                ((fq9) gb6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            mb6 mb6Var = this.f;
            this.f = null;
            if (mb6Var != null) {
                mb6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        zg8 zg8Var = this.e;
        this.e = null;
        jb6 jb6Var = this.d;
        if (jb6Var != null) {
            jb6Var.a = null;
        }
        gb6 gb6Var2 = this.b;
        if ((gb6Var2 instanceof zp9) && (videoSink = this.n) != null) {
            ((zp9) gb6Var2).L(videoSink);
        }
        this.n = null;
        if (zg8Var != null) {
            zg8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // yg8
    public final boolean s0() {
        return false;
    }

    @Override // yg8
    public final boolean u() {
        return false;
    }

    @Override // yg8
    public final boolean v() {
        return true;
    }

    @Override // yg8
    public final boolean y(boolean z, float f, ty9 ty9Var) {
        return false;
    }

    @Override // yg8
    public final boolean z() {
        return false;
    }

    @Override // yg8
    public final void O() {
    }

    @Override // yg8
    public final void R(float f) {
    }

    @Override // yg8
    public final void f(long j) {
    }

    @Override // yg8
    public final void v0(int i) {
    }

    @Override // yg8
    public final void j0(int i, ArrayList arrayList) {
    }

    @Override // yg8
    public final void l0(Canvas canvas, int i, int i2) {
    }
}
