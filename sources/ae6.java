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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ae6 implements nj8 {
    public static ae6 E;
    public rj8 a;
    public wd6 b;
    public gib c;
    public zd6 d;
    public oj8 e;
    public ce6 f;
    public xd6 h;
    public VideoSink n;
    public zw9 r;
    public boolean s;
    public final yd6 w = new yd6(this, 1);
    public LaunchActivity x;
    public boolean y;

    public static boolean a(wd6 wd6Var) {
        rj8 rj8Var;
        ae6 ae6Var = E;
        return (wd6Var == null || ae6Var == null || ae6Var.b != wd6Var || (rj8Var = ae6Var.a) == null || !rj8Var.f() || ae6Var.a.c == 0) ? false : true;
    }

    @Override // nj8
    public final boolean B() {
        return true;
    }

    @Override // nj8
    public final boolean B0() {
        return false;
    }

    @Override // nj8
    public final boolean C(boolean z, float f, m4a m4aVar) {
        return false;
    }

    @Override // nj8
    public final boolean D() {
        return false;
    }

    @Override // nj8
    public final void F(Rect rect) {
        rect.setEmpty();
    }

    @Override // nj8
    public final View G(LaunchActivity launchActivity) {
        wd6 wd6Var = this.b;
        return new xd6(launchActivity, wd6Var != null ? wd6Var.e : xgc.t0);
    }

    @Override // nj8
    public final void H(View view) {
        if (view == this.h) {
            zd6 zd6Var = this.d;
            if (zd6Var != null) {
                zd6Var.a = null;
            }
            this.h = null;
        }
        xd6 xd6Var = (xd6) view;
        ysb ysbVar = xd6Var.c;
        if (ysbVar != null) {
            ysbVar.e();
        }
        xd6Var.y = false;
        xd6Var.f(false, false);
    }

    @Override // nj8
    public final void L(View view) {
        xd6 xd6Var;
        wd6 wd6Var = this.b;
        if (wd6Var == null || view != (xd6Var = this.h)) {
            return;
        }
        if (wd6Var instanceof tv9) {
            this.r = ((tv9) wd6Var).U;
            this.s = true;
            xd6Var.a(wd6Var);
        } else {
            mv9 mv9Var = (mv9) wd6Var;
            this.n = mv9Var.b0;
            f().a = this.h.getSink();
            mv9Var.L(f());
        }
        this.b.F(1.0f);
        e(true);
    }

    @Override // nj8
    public final View M() {
        return null;
    }

    @Override // nj8
    public final boolean N() {
        wd6 wd6Var;
        gib gibVar = this.c;
        return (gibVar == null || gibVar.H0 || (wd6Var = this.b) == null || gibVar.B0 != wd6Var) ? false : true;
    }

    @Override // nj8
    public final void O(sj8 sj8Var) {
        wd6 wd6Var = this.b;
        if (wd6Var == null) {
            return;
        }
        if (wd6Var instanceof tv9) {
            tv9 tv9Var = (tv9) wd6Var;
            this.r = tv9Var.U;
            this.s = true;
            ce6 ce6Var = new ce6(sj8Var);
            this.f = ce6Var;
            tv9Var.L(ce6Var);
            return;
        }
        mv9 mv9Var = (mv9) wd6Var;
        this.e = new oj8(sj8Var);
        f().a = this.e;
        this.n = mv9Var.b0;
        mv9Var.L(f());
    }

    @Override // nj8
    public final int P() {
        return 0;
    }

    @Override // nj8
    public final int S() {
        int i;
        xd6 xd6Var;
        wd6 wd6Var = this.b;
        if (wd6Var instanceof tv9) {
            int i2 = ((tv9) wd6Var).W;
            if (i2 > 0) {
                return i2;
            }
            return 9;
        }
        zd6 zd6Var = this.d;
        if (zd6Var != null && zd6Var.b > 0) {
            return this.d.b;
        }
        gib gibVar = this.c;
        ysb ysbVar = (gibVar == null || (xd6Var = gibVar.E0) == null) ? null : xd6Var.c;
        if (ysbVar == null || (i = ysbVar.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // nj8
    public final boolean W() {
        wd6 wd6Var = this.b;
        return (wd6Var == null || wd6Var.w) ? false : true;
    }

    @Override // nj8
    public final boolean X() {
        return true;
    }

    @Override // nj8
    public final il8 a0() {
        return null;
    }

    @Override // nj8
    public final void b() {
        if (this.y) {
            return;
        }
        this.y = true;
        wd6 wd6Var = this.b;
        if (wd6Var != null) {
            wd6Var.F(0.0f);
        }
    }

    public final void c(wd6 wd6Var) {
        wd6 wd6Var2 = this.b;
        if (wd6Var2 != wd6Var) {
            if (wd6Var2 instanceof tv9) {
                ((tv9) wd6Var2).Y = null;
            }
            this.b = wd6Var;
            if (wd6Var instanceof tv9) {
                ((tv9) wd6Var).Y = new yd6(this, (byte) 0);
            }
        }
    }

    @Override // nj8
    public final boolean c0() {
        return false;
    }

    public final void e(boolean z) {
        uhb uhbVar;
        gib gibVar = this.c;
        if (gibVar == null || (uhbVar = gibVar.s) == null) {
            return;
        }
        uhbVar.setVisibility(z ? 8 : 0);
    }

    @Override // nj8
    public final void e0() {
        VideoSink videoSink;
        this.y = false;
        wd6 wd6Var = this.b;
        gib gibVar = this.c;
        boolean z = (this.h == null && this.n == null && !this.s) ? false : true;
        this.a = null;
        c(null);
        zd6 zd6Var = this.d;
        if (zd6Var != null) {
            zd6Var.a = null;
        }
        oj8 oj8Var = this.e;
        if (oj8Var != null) {
            oj8Var.a();
            this.e = null;
        }
        if (!z || gibVar == null) {
            this.c = null;
            if (wd6Var != null && !wd6Var.w && (gibVar == null || gibVar.B0 != wd6Var)) {
                if (wd6Var.n || wd6Var == wd6.N) {
                    wd6Var.d();
                } else {
                    wd6Var.h();
                }
            }
            ce6 ce6Var = this.f;
            if (ce6Var != null) {
                sj8 sj8Var = ce6Var.a;
                SurfaceTexture surfaceTexture = sj8Var.a;
                sj8Var.a = null;
                this.f = null;
                ce6Var.c(surfaceTexture);
                return;
            }
            return;
        }
        e(false);
        if ((wd6Var instanceof mv9) && (videoSink = this.n) != null) {
            ((mv9) wd6Var).L(videoSink);
        }
        if ((wd6Var instanceof tv9) && this.s) {
            ((tv9) wd6Var).L(this.r);
        }
        this.n = null;
        this.r = null;
        this.s = false;
        ce6 ce6Var2 = this.f;
        if (ce6Var2 != null) {
            sj8 sj8Var2 = ce6Var2.a;
            SurfaceTexture surfaceTexture2 = sj8Var2.a;
            sj8Var2.a = null;
            this.f = null;
            ce6Var2.c(surfaceTexture2);
        }
        this.c = null;
        gibVar.o(false);
    }

    public final zd6 f() {
        zd6 zd6Var = this.d;
        if (zd6Var != null) {
            return zd6Var;
        }
        zd6 zd6Var2 = new zd6(this);
        this.d = zd6Var2;
        return zd6Var2;
    }

    @Override // nj8
    public final boolean g() {
        return !this.y;
    }

    @Override // nj8
    public final long getDuration() {
        return 0L;
    }

    @Override // nj8
    public final void j() {
        if (this.y) {
            this.y = false;
            wd6 wd6Var = this.b;
            if (wd6Var != null) {
                wd6Var.F(1.0f);
            }
        }
    }

    @Override // nj8
    public final long k() {
        return 0L;
    }

    @Override // nj8
    public final void l(View view) {
        VideoSink videoSink;
        e(false);
        if (view == this.h) {
            zd6 zd6Var = this.d;
            if (zd6Var != null) {
                zd6Var.a = null;
            }
            wd6 wd6Var = this.b;
            if ((wd6Var instanceof mv9) && (videoSink = this.n) != null) {
                ((mv9) wd6Var).L(videoSink);
            }
            wd6 wd6Var2 = this.b;
            if ((wd6Var2 instanceof tv9) && this.s) {
                ((tv9) wd6Var2).L(this.r);
            }
            this.n = null;
            this.r = null;
            this.s = false;
            this.h = null;
        }
    }

    @Override // nj8
    public final void l0(View view) {
        this.h = (xd6) view;
    }

    @Override // nj8
    public final void n0() {
        LaunchActivity launchActivity;
        wd6 wd6Var = this.b;
        if (wd6Var != null) {
            int i = wd6Var.e;
            if (!wd6Var.w) {
                if (i != xgc.t0 && (launchActivity = LaunchActivity.H1) != null) {
                    launchActivity.N0(i);
                }
                e S = LaunchActivity.S();
                TL_stories.StoryItem t = yg7.s1(i).O1().t(wd6Var.c, wd6Var.b);
                if (t == null) {
                    t = wd6Var.a;
                }
                if (S != null && t != null && S.getContext() != null) {
                    S.getOrCreateStoryViewer().E(i, S.getContext(), t, null);
                    return;
                }
                rj8 rj8Var = this.a;
                if (rj8Var != null) {
                    rj8Var.b();
                    return;
                }
                return;
            }
        }
        rj8 rj8Var2 = this.a;
        if (rj8Var2 != null) {
            rj8Var2.b();
        }
    }

    @Override // nj8
    public final int o0() {
        int i;
        xd6 xd6Var;
        wd6 wd6Var = this.b;
        if (wd6Var instanceof tv9) {
            int i2 = ((tv9) wd6Var).X;
            if (i2 > 0) {
                return i2;
            }
            return 16;
        }
        zd6 zd6Var = this.d;
        if (zd6Var != null && zd6Var.c > 0) {
            return this.d.c;
        }
        gib gibVar = this.c;
        ysb ysbVar = (gibVar == null || (xd6Var = gibVar.E0) == null) ? null : xd6Var.c;
        if (ysbVar == null || (i = ysbVar.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // nj8
    public final int p() {
        return 0;
    }

    @Override // nj8
    public final float q0() {
        return 0.0f;
    }

    @Override // nj8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        VideoSink videoSink;
        if (this.f != null) {
            wd6 wd6Var = this.b;
            if ((wd6Var instanceof tv9) && this.s) {
                ((tv9) wd6Var).L(this.r);
            }
            this.r = null;
            this.s = false;
            ce6 ce6Var = this.f;
            this.f = null;
            if (ce6Var != null) {
                ce6Var.c(surfaceTexture);
                return;
            } else {
                surfaceTexture.release();
                return;
            }
        }
        oj8 oj8Var = this.e;
        this.e = null;
        zd6 zd6Var = this.d;
        if (zd6Var != null) {
            zd6Var.a = null;
        }
        wd6 wd6Var2 = this.b;
        if ((wd6Var2 instanceof mv9) && (videoSink = this.n) != null) {
            ((mv9) wd6Var2).L(videoSink);
        }
        this.n = null;
        if (oj8Var != null) {
            oj8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // nj8
    public final boolean u() {
        return false;
    }

    @Override // nj8
    public final boolean x0() {
        return true;
    }

    @Override // nj8
    public final void R() {
    }

    @Override // nj8
    public final void C0(int i) {
    }

    @Override // nj8
    public final void T(float f) {
    }

    @Override // nj8
    public final void d(long j) {
    }

    @Override // nj8
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override // nj8
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
