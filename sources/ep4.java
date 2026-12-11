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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ep4 {
    public static final hua W = new hua(new ul4((byte) 8), new ul4((byte) 9));
    public static final hua X = new hua(new ul4((byte) 10), new ul4((byte) 11));
    public int A;
    public int B;
    public float E;
    public float F;
    public zxa G;
    public zxa H;
    public t6a J;
    public boolean K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public boolean R;
    public final dm8 a;
    public final am8 b;
    public final Activity c;
    public final boolean d;
    public WindowManager e;
    public boolean g;
    public boolean h;
    public boolean i;
    public dp4 j;
    public wo4 k;
    public em8 l;
    public View m;
    public ImageView n;
    public wo4 o;
    public ImageView p;
    public cp4 q;
    public bp4 r;
    public ScaleGestureDetector s;
    public fj4 t;
    public boolean u;
    public boolean v;
    public View w;
    public boolean x;
    public ValueAnimator y;
    public boolean z;
    public final WindowManager.LayoutParams f = new WindowManager.LayoutParams();
    public float C = 1.0f;
    public float D = 1.4f;
    public final zmc I = new zmc(false);
    public final float[] S = new float[2];
    public final uo4 T = new uo4(this, 2);
    public final xo4 U = new xo4(this, 0 == true ? 1 : 0);
    public final xo4 V = new xo4(this, 1);

    /* JADX WARN: Multi-variable type inference failed */
    public ep4(dm8 dm8Var, Activity activity) {
        this.a = dm8Var;
        am8 am8Var = dm8Var.a;
        this.b = am8Var;
        this.c = activity;
        this.d = am8Var.U() == 1;
    }

    public static float e(float f, float f2) {
        return i2f.a(f, n(), (am.q.y - f2) - n());
    }

    public static int j(float f) {
        Point point = am.q;
        return (int) (Math.min(point.x, point.y) * (f >= 1.0f ? 0.35f : 0.6f));
    }

    public static void k(RectF rectF, int i, int i2) {
        float f = (i <= 0 || i2 <= 0) ? 0.5625f : i2 / i;
        SharedPreferences sharedPreferences = (SharedPreferences) w64.J(false).b;
        float f2 = sharedPreferences.getFloat("scale_factor", 1.0f);
        float j = j(f) * f2;
        float j2 = ((int) (j(f) * f)) * f2;
        float f3 = sharedPreferences.getFloat("x", -1.0f);
        float f4 = sharedPreferences.getFloat("y", -1.0f);
        float p = f3 != -1.0f ? p(f3, j) : (am.q.x - j) - n();
        float e = (f4 != -1.0f ? e(f4, j2) : n()) + am.m;
        rectF.set(p, e, j + p, j2 + e);
    }

    public static float n() {
        return am.M(16.0f);
    }

    public static float p(float f, float f2) {
        float f3 = (f2 / 2.0f) + f;
        int i = am.q.x;
        return f3 >= ((float) i) / 2.0f ? (i - f2) - n() : n();
    }

    public final void a() {
        if (this.h) {
            return;
        }
        boolean z = !this.d && this.b.G() && Settings.canDrawOverlays(this.c);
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
        boolean z2 = this.b.z();
        this.i = z2;
        WindowManager.LayoutParams layoutParams2 = this.f;
        layoutParams2.flags = 520;
        if (z2) {
            layoutParams2.flags = 8712;
        }
        layoutParams2.dimAmount = 0.0f;
        layoutParams2.width = this.A;
        layoutParams2.height = this.B;
        layoutParams2.x = (int) this.E;
        layoutParams2.y = (int) this.F;
        try {
            am.v3(this.e, this.j, layoutParams2);
            this.e.addView(this.j, this.f);
            this.h = true;
            ne3.e("floating window added, overlay=" + this.g);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final boolean b() {
        return (this.N || this.K || this.u || this.s.isInProgress() || !this.R) ? false : true;
    }

    public final boolean c() {
        am8 am8Var = this.b;
        if (am8Var.K0()) {
            return am8Var.k() != -9223372036854775807L && am8Var.getDuration() >= 15000;
        }
        return false;
    }

    public final void d() {
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.z) {
            am.r(this.V);
            this.z = false;
        }
        am.r(this.U);
        am.r(this.T);
        bp4 bp4Var = this.r;
        if (bp4Var != null) {
            bp4Var.removeCallbacks(bp4Var.b);
        }
        this.R = false;
        this.u = false;
        this.w = null;
        this.b.W();
    }

    public final void f(ok8 ok8Var) {
        m();
        em8 em8Var = this.l;
        this.l = null;
        if (em8Var != null) {
            am.E2(em8Var);
        }
        View view = this.m;
        if (view != null) {
            am.E2(view);
            this.m = null;
        }
        ok8Var.run();
        if (em8Var != null) {
            SurfaceTexture surfaceTexture = em8Var.a;
            em8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        dp4 dp4Var = this.j;
        if (dp4Var == null || !dp4Var.isAttachedToWindow()) {
            float f = this.E;
            float f2 = this.F + am.m;
            rectF.set(f, f2, this.A + f, this.B + f2);
        } else {
            int[] iArr = new int[2];
            this.j.getLocationOnScreen(iArr);
            rectF.set(iArr[0], iArr[1], r1 + this.A, r0 + this.B);
        }
    }

    public final float h() {
        return Math.max(Math.max(0.0f, -this.E), (this.E + this.A) - am.q.x);
    }

    public final int i() {
        am8 am8Var = this.b;
        int X2 = am8Var.X();
        int v0 = am8Var.v0();
        return j((X2 <= 0 || v0 <= 0) ? 0.5625f : v0 / X2);
    }

    public final void l() {
        if (this.b.f()) {
            this.K = false;
        }
        u();
        s();
        t();
        bp4 bp4Var = this.r;
        if (bp4Var != null) {
            bp4Var.invalidate();
        }
    }

    public final void m() {
        if (this.h) {
            this.h = false;
            try {
                this.e.removeViewImmediate(this.j);
            } catch (Exception e) {
                lf4.g(e, true);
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
        float f3 = am.q.x;
        if (f2 < f3 / 2.0f) {
            f3 = -i;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f3);
        ofFloat.addUpdateListener(new zn1(this, this.j.getAlpha(), (byte) 5));
        ofFloat.addListener(new yo4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(r63.f);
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
        duration.setInterpolator(r63.f);
        this.y.addUpdateListener(new wc4((Object) this, (byte) 9));
        this.y.addListener(new yo4(this, (byte) 1));
        this.y.start();
    }

    public final void r() {
        am8 am8Var = this.b;
        if (am8Var.f()) {
            am8Var.b();
        } else {
            if (this.K) {
                am8Var.e(0L);
                this.K = false;
            }
            am8Var.i();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.p == null) {
            return;
        }
        xo4 xo4Var = this.U;
        am.r(xo4Var);
        if (this.b.f()) {
            this.p.setImageResource(R.drawable.pip_pause_large);
            am.g3(xo4Var, 500L);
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
        am8 am8Var = this.b;
        long duration = am8Var.getDuration();
        if (duration > 0) {
            this.L = am8Var.k() / duration;
        }
        this.M = Math.max(this.M, am8Var.x0());
        this.q.invalidate();
    }

    public final void u() {
        if (this.h) {
            boolean z = this.b.z();
            boolean z2 = this.i;
            if (z != z2) {
                this.i = !z2;
                WindowManager.LayoutParams layoutParams = this.f;
                if (z2) {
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
                zxa zxaVar = this.G;
                if (zxaVar != null) {
                    zxaVar.d();
                    this.H.d();
                }
            }
        }
    }
}
