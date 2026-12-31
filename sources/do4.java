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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class do4 {
    public static final hpa X = new hpa(new tk4((byte) 12), new tk4((byte) 13));
    public static final hpa Y = new hpa(new tk4((byte) 14), new tk4((byte) 15));
    public boolean A;
    public int B;
    public int C;
    public float F;
    public float G;
    public ata H;
    public ata I;
    public d3a K;
    public boolean L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public AnimatorSet R;
    public boolean S;
    public final wn4 V;
    public final vj8 a;
    public final sj8 b;
    public final Activity c;
    public final boolean d;
    public final boolean e;
    public WindowManager f;
    public boolean h;
    public boolean i;
    public boolean j;
    public co4 k;
    public vn4 l;
    public wj8 m;
    public View n;
    public ImageView o;
    public vn4 p;
    public ImageView q;
    public bd r;
    public bo4 s;
    public ScaleGestureDetector t;
    public b93 u;
    public boolean v;
    public boolean w;
    public View x;
    public boolean y;
    public ValueAnimator z;
    public final WindowManager.LayoutParams g = new WindowManager.LayoutParams();
    public float D = 1.0f;
    public float E = 1.4f;
    public final imf J = new imf(false);
    public final float[] T = new float[2];
    public final tn4 U = new tn4(this, 2);
    public final wn4 W = new wn4(this, 1);

    public do4(vj8 vj8Var, Activity activity) {
        boolean z = false;
        z = false;
        this.V = new wn4(this, z ? (byte) 1 : (byte) 0);
        this.a = vj8Var;
        sj8 sj8Var = vj8Var.a;
        this.b = sj8Var;
        this.c = activity;
        boolean z2 = sj8Var.S() == 1;
        this.d = z2;
        if (z2 && sj8Var.u0()) {
            z = true;
        }
        this.e = z;
    }

    public static float e(float f, float f2) {
        return o3i.a(f, n(), (pm.q.y - f2) - n());
    }

    public static int j(float f) {
        Point point = pm.q;
        return (int) (Math.min(point.x, point.y) * (f >= 1.0f ? 0.35f : 0.6f));
    }

    public static void k(RectF rectF, int i, int i2) {
        float f = (i <= 0 || i2 <= 0) ? 0.5625f : i2 / i;
        SharedPreferences sharedPreferences = ao4.c(false).a;
        float f2 = sharedPreferences.getFloat("scale_factor", 1.0f);
        float j = j(f) * f2;
        float j2 = ((int) (j(f) * f)) * f2;
        float f3 = sharedPreferences.getFloat("x", -1.0f);
        float f4 = sharedPreferences.getFloat("y", -1.0f);
        float p = f3 != -1.0f ? p(f3, j) : (pm.q.x - j) - n();
        float e = (f4 != -1.0f ? e(f4, j2) : n()) + pm.m;
        rectF.set(p, e, j + p, j2 + e);
    }

    public static float n() {
        return pm.M(16.0f);
    }

    public static float p(float f, float f2) {
        float f3 = (f2 / 2.0f) + f;
        int i = pm.q.x;
        return f3 >= ((float) i) / 2.0f ? (i - f2) - n() : n();
    }

    public final void a() {
        if (this.i) {
            return;
        }
        boolean z = !this.d && this.b.x() && Settings.canDrawOverlays(this.c);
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
            pm.x3(this.f, this.k, layoutParams2);
            this.f.addView(this.k, this.g);
            this.i = true;
            gd3.e("floating window added, overlay=" + this.h);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final boolean b() {
        return (this.O || this.L || this.v || this.t.isInProgress() || !this.S) ? false : true;
    }

    public final boolean c() {
        sj8 sj8Var = this.b;
        if (sj8Var.y0()) {
            return sj8Var.k() != -9223372036854775807L && sj8Var.getDuration() >= 15000;
        }
        return false;
    }

    public final void d() {
        ValueAnimator valueAnimator = this.z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.A) {
            pm.r(this.W);
            this.A = false;
        }
        pm.r(this.V);
        pm.r(this.U);
        bo4 bo4Var = this.s;
        if (bo4Var != null) {
            bo4Var.removeCallbacks(bo4Var.c);
        }
        this.S = false;
        this.v = false;
        this.x = null;
        this.b.U();
    }

    public final void f(ke8 ke8Var) {
        m();
        wj8 wj8Var = this.m;
        this.m = null;
        if (wj8Var != null) {
            pm.F2(wj8Var);
        }
        View view = this.n;
        if (view != null) {
            pm.F2(view);
            this.n = null;
        }
        ke8Var.run();
        if (wj8Var != null) {
            SurfaceTexture surfaceTexture = wj8Var.a;
            wj8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        co4 co4Var = this.k;
        if (co4Var == null || !co4Var.isAttachedToWindow()) {
            float f = this.F;
            float f2 = this.G + pm.m;
            rectF.set(f, f2, this.B + f, this.C + f2);
        } else {
            int[] iArr = new int[2];
            this.k.getLocationOnScreen(iArr);
            rectF.set(iArr[0], iArr[1], r1 + this.B, r0 + this.C);
        }
    }

    public final float h() {
        return Math.max(Math.max(0.0f, -this.F), (this.F + this.B) - pm.q.x);
    }

    public final int i() {
        sj8 sj8Var = this.b;
        int X2 = sj8Var.X();
        int m0 = sj8Var.m0();
        return j((X2 <= 0 || m0 <= 0) ? 0.5625f : m0 / X2);
    }

    public final void l() {
        if (this.b.g()) {
            this.L = false;
        }
        u();
        s();
        t();
        bo4 bo4Var = this.s;
        if (bo4Var != null) {
            bo4Var.invalidate();
        }
    }

    public final void m() {
        if (this.i) {
            this.i = false;
            try {
                this.f.removeViewImmediate(this.k);
            } catch (Exception e) {
                qe4.g(e, true);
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
        float f3 = pm.q.x;
        if (f2 < f3 / 2.0f) {
            f3 = -i;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f3);
        ofFloat.addUpdateListener(new gn1(this, this.k.getAlpha(), (byte) 5));
        ofFloat.addListener(new xn4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(t43.f);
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
        duration.setInterpolator(t43.f);
        this.z.addUpdateListener(new nb4((Object) this, (byte) 11));
        this.z.addListener(new xn4(this, (byte) 1));
        this.z.start();
    }

    public final void r() {
        sj8 sj8Var = this.b;
        if (sj8Var.g()) {
            sj8Var.e();
        } else {
            if (this.L) {
                sj8Var.f(0L);
                this.L = false;
            }
            sj8Var.i();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.q == null) {
            return;
        }
        wn4 wn4Var = this.V;
        pm.r(wn4Var);
        if (this.b.g()) {
            this.q.setImageResource(R.drawable.pip_pause_large);
            pm.i3(wn4Var, 500L);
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
        sj8 sj8Var = this.b;
        long duration = sj8Var.getDuration();
        if (duration > 0) {
            this.M = sj8Var.k() / duration;
        }
        this.N = Math.max(this.N, sj8Var.q0());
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
                ata ataVar = this.H;
                if (ataVar != null) {
                    ataVar.d();
                    this.I.d();
                }
            }
        }
    }
}
