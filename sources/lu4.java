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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class lu4 {
    public static final g4b X = new g4b(new zq4((byte) 13), new zq4((byte) 14));
    public static final g4b Y = new g4b(new zq4((byte) 15), new zq4((byte) 16));
    public boolean A;
    public int B;
    public int C;
    public float F;
    public float G;
    public a8b H;
    public a8b I;
    public ega K;
    public boolean L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public AnimatorSet R;
    public boolean S;
    public final eu4 V;
    public final hu8 a;
    public final eu8 b;
    public final Activity c;
    public final boolean d;
    public final boolean e;
    public WindowManager f;
    public boolean h;
    public boolean i;
    public boolean j;
    public ku4 k;
    public du4 l;
    public iu8 m;
    public View n;
    public ImageView o;
    public du4 p;
    public ImageView q;
    public dd r;
    public ju4 s;
    public ScaleGestureDetector t;
    public al3 u;
    public boolean v;
    public boolean w;
    public View x;
    public boolean y;
    public ValueAnimator z;
    public final WindowManager.LayoutParams g = new WindowManager.LayoutParams();
    public float D = 1.0f;
    public float E = 1.4f;
    public final jie J = new jie(false);
    public final float[] T = new float[2];
    public final bu4 U = new bu4(this, 2);
    public final eu4 W = new eu4(this, 1);

    public lu4(hu8 hu8Var, Activity activity) {
        boolean z = false;
        z = false;
        this.V = new eu4(this, z ? (byte) 1 : (byte) 0);
        this.a = hu8Var;
        eu8 eu8Var = hu8Var.a;
        this.b = eu8Var;
        this.c = activity;
        boolean z2 = eu8Var.N() == 1;
        this.d = z2;
        if (z2 && eu8Var.z0()) {
            z = true;
        }
        this.e = z;
    }

    public static float e(float f, float f2) {
        return lzg.a(f, n(), (an.q.y - f2) - n());
    }

    public static int j(float f) {
        Point point = an.q;
        return (int) (Math.min(point.x, point.y) * (f >= 1.0f ? 0.35f : 0.6f));
    }

    public static void k(RectF rectF, int i, int i2) {
        float f = (i <= 0 || i2 <= 0) ? 0.5625f : i2 / i;
        SharedPreferences sharedPreferences = iu4.c(false).a;
        float f2 = sharedPreferences.getFloat("scale_factor", 1.0f);
        float j = j(f) * f2;
        float j2 = ((int) (j(f) * f)) * f2;
        float f3 = sharedPreferences.getFloat("x", -1.0f);
        float f4 = sharedPreferences.getFloat("y", -1.0f);
        float p = f3 != -1.0f ? p(f3, j) : (an.q.x - j) - n();
        float e = (f4 != -1.0f ? e(f4, j2) : n()) + an.m;
        rectF.set(p, e, j + p, j2 + e);
    }

    public static float n() {
        return an.M(16.0f);
    }

    public static float p(float f, float f2) {
        float f3 = (f2 / 2.0f) + f;
        int i = an.q.x;
        return f3 >= ((float) i) / 2.0f ? (i - f2) - n() : n();
    }

    public final void a() {
        if (this.i) {
            return;
        }
        boolean z = !this.d && this.b.y() && Settings.canDrawOverlays(this.c);
        this.h = z;
        this.f = (WindowManager) (z ? a.b : this.c).getSystemService("window");
        WindowManager.LayoutParams layoutParams = this.g;
        layoutParams.token = null;
        layoutParams.gravity = 51;
        layoutParams.format = -3;
        if (this.h) {
            layoutParams.type = Build.VERSION.SDK_INT >= 26 ? 2038 : 2002;
        } else {
            layoutParams.type = 2;
        }
        boolean t = this.b.t();
        this.j = t;
        WindowManager.LayoutParams layoutParams2 = this.g;
        layoutParams2.flags = 520;
        if (t) {
            layoutParams2.flags = 8712;
        }
        layoutParams2.dimAmount = 0.0f;
        layoutParams2.width = this.B;
        layoutParams2.height = this.C;
        layoutParams2.x = (int) this.F;
        layoutParams2.y = (int) this.G;
        try {
            an.x3(this.f, this.k, layoutParams2);
            this.f.addView(this.k, this.g);
            this.i = true;
            qh3.e("floating window added, overlay=" + this.h);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final boolean b() {
        return (this.O || this.L || this.v || this.t.isInProgress() || !this.S) ? false : true;
    }

    public final boolean c() {
        eu8 eu8Var = this.b;
        if (eu8Var.G0()) {
            return eu8Var.j() != -9223372036854775807L && eu8Var.getDuration() >= 15000;
        }
        return false;
    }

    public final void d() {
        ValueAnimator valueAnimator = this.z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.A) {
            an.r(this.W);
            this.A = false;
        }
        an.r(this.V);
        an.r(this.U);
        ju4 ju4Var = this.s;
        if (ju4Var != null) {
            ju4Var.removeCallbacks(ju4Var.c);
        }
        this.S = false;
        this.v = false;
        this.x = null;
        this.b.P();
    }

    public final void f(vo8 vo8Var) {
        m();
        iu8 iu8Var = this.m;
        this.m = null;
        if (iu8Var != null) {
            an.F2(iu8Var);
        }
        View view = this.n;
        if (view != null) {
            an.F2(view);
            this.n = null;
        }
        vo8Var.run();
        if (iu8Var != null) {
            SurfaceTexture surfaceTexture = iu8Var.a;
            iu8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        ku4 ku4Var = this.k;
        if (ku4Var == null || !ku4Var.isAttachedToWindow()) {
            float f = this.F;
            float f2 = this.G + an.m;
            rectF.set(f, f2, this.B + f, this.C + f2);
        } else {
            int[] iArr = new int[2];
            this.k.getLocationOnScreen(iArr);
            rectF.set(iArr[0], iArr[1], r1 + this.B, r0 + this.C);
        }
    }

    public final float h() {
        return Math.max(Math.max(0.0f, -this.F), (this.F + this.B) - an.q.x);
    }

    public final int i() {
        eu8 eu8Var = this.b;
        int R = eu8Var.R();
        int q0 = eu8Var.q0();
        return j((R <= 0 || q0 <= 0) ? 0.5625f : q0 / R);
    }

    public final void l() {
        if (this.b.g()) {
            this.L = false;
        }
        u();
        s();
        t();
        ju4 ju4Var = this.s;
        if (ju4Var != null) {
            ju4Var.invalidate();
        }
    }

    public final void m() {
        if (this.i) {
            this.i = false;
            try {
                this.f.removeViewImmediate(this.k);
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    public final void o() {
        this.P = true;
        d();
        this.H.d();
        this.I.d();
        float f = this.F;
        int i = this.B;
        float f2 = (i / 2.0f) + f;
        float f3 = an.q.x;
        if (f2 < f3 / 2.0f) {
            f3 = -i;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f3);
        ofFloat.addUpdateListener(new kp1(this, this.k.getAlpha(), (byte) 5));
        ofFloat.addListener(new fu4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(c93.f);
        ofFloat.start();
    }

    public final void q(boolean z) {
        if (this.p == null) {
            return;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
        this.z = duration;
        duration.setInterpolator(c93.f);
        this.z.addUpdateListener(new fh4((Object) this, (byte) 11));
        this.z.addListener(new fu4(this, (byte) 1));
        this.z.start();
    }

    public final void r() {
        eu8 eu8Var = this.b;
        if (eu8Var.g()) {
            eu8Var.b();
        } else {
            if (this.L) {
                eu8Var.c(0L);
                this.L = false;
            }
            eu8Var.i();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.q == null) {
            return;
        }
        eu4 eu4Var = this.V;
        an.r(eu4Var);
        if (this.b.g()) {
            this.q.setImageResource(R.drawable.pip_pause_large);
            an.i3(eu4Var, 500L);
            return;
        }
        boolean z = this.L;
        ImageView imageView = this.q;
        if (z) {
            imageView.setImageResource(R.drawable.pip_replay_large);
        } else {
            imageView.setImageResource(R.drawable.pip_play_large);
        }
    }

    public final void t() {
        if (this.r == null || this.L) {
            return;
        }
        eu8 eu8Var = this.b;
        long duration = eu8Var.getDuration();
        if (duration > 0) {
            this.M = eu8Var.j() / duration;
        }
        this.N = Math.max(this.N, eu8Var.t0());
        this.r.invalidate();
    }

    public final void u() {
        if (this.i) {
            boolean t = this.b.t();
            boolean z = this.j;
            if (t != z) {
                this.j = !z;
                WindowManager.LayoutParams layoutParams = this.g;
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
        if (this.i) {
            try {
                this.f.updateViewLayout(this.k, this.g);
            } catch (IllegalArgumentException unused) {
                a8b a8bVar = this.H;
                if (a8bVar != null) {
                    a8bVar.d();
                    this.I.d();
                }
            }
        }
    }
}
