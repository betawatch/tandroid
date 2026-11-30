// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.provider.Settings;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class um4 {
    public static final noa W = new noa(new uj4((byte) 6), new uj4((byte) 7));
    public static final noa X = new noa(new uj4((byte) 8), new uj4((byte) 9));
    public int A;
    public int B;
    public float E;
    public float F;
    public hsa G;
    public hsa H;
    public n1a J;
    public boolean K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public boolean R;
    public final og8 a;
    public final lg8 b;
    public final Activity c;
    public final boolean d;
    public WindowManager e;
    public boolean g;
    public boolean h;
    public boolean i;
    public tm4 j;
    public mm4 k;
    public pg8 l;
    public View m;
    public ImageView n;
    public mm4 o;
    public ImageView p;
    public sm4 q;
    public rm4 r;
    public ScaleGestureDetector s;
    public ui4 t;
    public boolean u;
    public boolean v;
    public View w;
    public boolean x;
    public ValueAnimator y;
    public boolean z;
    public final WindowManager.LayoutParams f = new WindowManager.LayoutParams();
    public float C = 1.0f;
    public float D = 1.4f;
    public final ihc I = new ihc(false);
    public final float[] S = new float[2];
    public final jm4 T = new jm4(this, 2);
    public final nm4 U = new nm4(this, 0 == true ? 1 : 0);
    public final nm4 V = new nm4(this, 1);

    /* JADX WARN: Multi-variable type inference failed */
    public um4(og8 og8Var, Activity activity) {
        this.a = og8Var;
        lg8 lg8Var = og8Var.a;
        this.b = lg8Var;
        this.c = activity;
        this.d = lg8Var.S() == 1;
    }

    public static float e(float f, float f2) {
        return bwe.a(f, n(), (gl.q.y - f2) - n());
    }

    public static int j(float f) {
        Point point = gl.q;
        return (int) (Math.min(point.x, point.y) * (f >= 1.0f ? 0.35f : 0.6f));
    }

    public static void k(RectF rectF, int i, int i2) {
        float f = (i <= 0 || i2 <= 0) ? 0.5625f : i2 / i;
        SharedPreferences sharedPreferences = (SharedPreferences) hk4.Q(false).b;
        float f2 = sharedPreferences.getFloat("scale_factor", 1.0f);
        float j = j(f) * f2;
        float j2 = ((int) (j(f) * f)) * f2;
        float f3 = sharedPreferences.getFloat("x", -1.0f);
        float f4 = sharedPreferences.getFloat("y", -1.0f);
        float p = f3 != -1.0f ? p(f3, j) : (gl.q.x - j) - n();
        float e = (f4 != -1.0f ? e(f4, j2) : n()) + gl.m;
        rectF.set(p, e, j + p, j2 + e);
    }

    public static float n() {
        return gl.M(16.0f);
    }

    public static float p(float f, float f2) {
        float f3 = (f2 / 2.0f) + f;
        int i = gl.q.x;
        return f3 >= ((float) i) / 2.0f ? (i - f2) - n() : n();
    }

    public final void a() {
        if (this.h) {
            return;
        }
        boolean z = !this.d && this.b.E() && Settings.canDrawOverlays(this.c);
        this.g = z;
        this.e = (WindowManager) (z ? a.b : this.c).getSystemService("window");
        WindowManager.LayoutParams layoutParams = this.f;
        layoutParams.token = null;
        layoutParams.gravity = 51;
        layoutParams.format = -3;
        if (this.g) {
            layoutParams.type = Build.VERSION.SDK_INT >= 26 ? 2038 : 2002;
        } else {
            layoutParams.type = 2;
        }
        boolean v = this.b.v();
        this.i = v;
        WindowManager.LayoutParams layoutParams2 = this.f;
        layoutParams2.flags = 520;
        if (v) {
            layoutParams2.flags = 8712;
        }
        layoutParams2.dimAmount = 0.0f;
        layoutParams2.width = this.A;
        layoutParams2.height = this.B;
        layoutParams2.x = (int) this.E;
        layoutParams2.y = (int) this.F;
        try {
            gl.t3(this.e, this.j, layoutParams2);
            this.e.addView(this.j, this.f);
            this.h = true;
            oc3.e("floating window added, overlay=" + this.g);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final boolean b() {
        return (this.N || this.K || this.u || this.s.isInProgress() || !this.R) ? false : true;
    }

    public final boolean c() {
        lg8 lg8Var = this.b;
        if (lg8Var.E0()) {
            return lg8Var.k() != -9223372036854775807L && lg8Var.getDuration() >= 15000;
        }
        return false;
    }

    public final void d() {
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.z) {
            gl.r(this.V);
            this.z = false;
        }
        gl.r(this.U);
        gl.r(this.T);
        rm4 rm4Var = this.r;
        if (rm4Var != null) {
            rm4Var.removeCallbacks(rm4Var.b);
        }
        this.R = false;
        this.u = false;
        this.w = null;
        this.b.T();
    }

    public final void f(h58 h58Var) {
        m();
        pg8 pg8Var = this.l;
        this.l = null;
        if (pg8Var != null) {
            gl.C2(pg8Var);
        }
        View view = this.m;
        if (view != null) {
            gl.C2(view);
            this.m = null;
        }
        h58Var.run();
        if (pg8Var != null) {
            SurfaceTexture surfaceTexture = pg8Var.a;
            pg8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        tm4 tm4Var = this.j;
        if (tm4Var == null || !tm4Var.isAttachedToWindow()) {
            float f = this.E;
            float f2 = this.F + gl.m;
            rectF.set(f, f2, this.A + f, this.B + f2);
        } else {
            int[] iArr = new int[2];
            this.j.getLocationOnScreen(iArr);
            rectF.set(iArr[0], iArr[1], r1 + this.A, r0 + this.B);
        }
    }

    public final float h() {
        return Math.max(Math.max(0.0f, -this.E), (this.E + this.A) - gl.q.x);
    }

    public final int i() {
        lg8 lg8Var = this.b;
        int U = lg8Var.U();
        int q0 = lg8Var.q0();
        return j((U <= 0 || q0 <= 0) ? 0.5625f : q0 / U);
    }

    public final void l() {
        if (this.b.i()) {
            this.K = false;
        }
        u();
        s();
        t();
        rm4 rm4Var = this.r;
        if (rm4Var != null) {
            rm4Var.invalidate();
        }
    }

    public final void m() {
        if (this.h) {
            this.h = false;
            try {
                this.e.removeViewImmediate(this.j);
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    public final void o() {
        this.O = true;
        d();
        this.G.d();
        this.H.d();
        float f = this.E;
        int i = this.A;
        float f2 = (i / 2.0f) + f;
        float f3 = gl.q.x;
        if (f2 < f3 / 2.0f) {
            f3 = -i;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f3);
        ofFloat.addUpdateListener(new sm1(this, this.j.getAlpha(), (byte) 5));
        ofFloat.addListener(new om4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(t43.f);
        ofFloat.start();
    }

    public final void q(boolean z) {
        if (this.o == null) {
            return;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
        this.y = duration;
        duration.setInterpolator(t43.f);
        this.y.addUpdateListener(new zh4((Object) this, (byte) 3));
        this.y.addListener(new om4(this, (byte) 1));
        this.y.start();
    }

    public final void r() {
        lg8 lg8Var = this.b;
        if (lg8Var.i()) {
            lg8Var.b();
        } else {
            if (this.K) {
                lg8Var.g(0L);
                this.K = false;
            }
            lg8Var.j();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.p == null) {
            return;
        }
        nm4 nm4Var = this.U;
        gl.r(nm4Var);
        if (this.b.i()) {
            this.p.setImageResource(R.drawable.pip_pause_large);
            gl.e3(nm4Var, 500L);
            return;
        }
        boolean z = this.K;
        ImageView imageView = this.p;
        if (z) {
            imageView.setImageResource(R.drawable.pip_replay_large);
        } else {
            imageView.setImageResource(R.drawable.pip_play_large);
        }
    }

    public final void t() {
        if (this.q == null || this.K) {
            return;
        }
        lg8 lg8Var = this.b;
        long duration = lg8Var.getDuration();
        if (duration > 0) {
            this.L = lg8Var.k() / duration;
        }
        this.M = Math.max(this.M, lg8Var.r0());
        this.q.invalidate();
    }

    public final void u() {
        if (this.h) {
            boolean v = this.b.v();
            boolean z = this.i;
            if (v != z) {
                this.i = !z;
                WindowManager.LayoutParams layoutParams = this.f;
                if (z) {
                    layoutParams.flags &= -8193;
                } else {
                    layoutParams.flags |= TLObject.FLAG_13;
                }
                v();
            }
        }
    }

    public final void v() {
        if (this.h) {
            try {
                this.e.updateViewLayout(this.j, this.f);
            } catch (IllegalArgumentException unused) {
                hsa hsaVar = this.G;
                if (hsaVar != null) {
                    hsaVar.d();
                    this.H.d();
                }
            }
        }
    }
}
