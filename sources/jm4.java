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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class jm4 {
    public static final kka X = new kka(new zi4((byte) 12), new zi4((byte) 13));
    public static final kka Y = new kka(new zi4((byte) 14), new zi4((byte) 15));
    public boolean A;
    public int B;
    public int C;
    public float F;
    public float G;
    public eoa H;
    public eoa I;
    public ty9 K;
    public boolean L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public AnimatorSet R;
    public boolean S;
    public final cm4 V;
    public final bh8 a;
    public final yg8 b;
    public final Activity c;
    public final boolean d;
    public final boolean e;
    public WindowManager f;
    public boolean h;
    public boolean i;
    public boolean j;
    public im4 k;
    public bm4 l;
    public ch8 m;
    public View n;
    public ImageView o;
    public bm4 p;
    public ImageView q;
    public bd r;
    public hm4 s;
    public ScaleGestureDetector t;
    public o53 u;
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
    public final zl4 U = new zl4(this, 2);
    public final cm4 W = new cm4(this, 1);

    public jm4(bh8 bh8Var, Activity activity) {
        boolean z = false;
        z = false;
        this.V = new cm4(this, z ? (byte) 1 : (byte) 0);
        this.a = bh8Var;
        yg8 yg8Var = bh8Var.a;
        this.b = yg8Var;
        this.c = activity;
        boolean z2 = yg8Var.M() == 1;
        this.d = z2;
        if (z2 && yg8Var.p0()) {
            z = true;
        }
        this.e = z;
    }

    public static float e(float f, float f2) {
        return s3i.a(f, n(), (pm.q.y - f2) - n());
    }

    public static int j(float f) {
        Point point = pm.q;
        return (int) (Math.min(point.x, point.y) * (f >= 1.0f ? 0.35f : 0.6f));
    }

    public static void k(RectF rectF, int i, int i2) {
        float f = (i <= 0 || i2 <= 0) ? 0.5625f : i2 / i;
        SharedPreferences sharedPreferences = gm4.c(false).a;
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
        boolean z = !this.d && this.b.v() && Settings.canDrawOverlays(this.c);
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
        boolean u = this.b.u();
        this.j = u;
        WindowManager.LayoutParams layoutParams2 = this.g;
        layoutParams2.flags = 520;
        if (u) {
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
            cc3.d("floating window added, overlay=" + this.h);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final boolean b() {
        return (this.O || this.L || this.v || this.t.isInProgress() || !this.S) ? false : true;
    }

    public final boolean c() {
        yg8 yg8Var = this.b;
        if (yg8Var.s0()) {
            return yg8Var.l() != -9223372036854775807L && yg8Var.getDuration() >= 15000;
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
        hm4 hm4Var = this.s;
        if (hm4Var != null) {
            hm4Var.removeCallbacks(hm4Var.c);
        }
        this.S = false;
        this.v = false;
        this.x = null;
        this.b.O();
    }

    public final void f(rb8 rb8Var) {
        m();
        ch8 ch8Var = this.m;
        this.m = null;
        if (ch8Var != null) {
            pm.F2(ch8Var);
        }
        View view = this.n;
        if (view != null) {
            pm.F2(view);
            this.n = null;
        }
        rb8Var.run();
        if (ch8Var != null) {
            SurfaceTexture surfaceTexture = ch8Var.a;
            ch8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        im4 im4Var = this.k;
        if (im4Var == null || !im4Var.isAttachedToWindow()) {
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
        yg8 yg8Var = this.b;
        int Q = yg8Var.Q();
        int f0 = yg8Var.f0();
        return j((Q <= 0 || f0 <= 0) ? 0.5625f : f0 / Q);
    }

    public final void l() {
        if (this.b.j()) {
            this.L = false;
        }
        u();
        s();
        t();
        hm4 hm4Var = this.s;
        if (hm4Var != null) {
            hm4Var.invalidate();
        }
    }

    public final void m() {
        if (this.i) {
            this.i = false;
            try {
                this.f.removeViewImmediate(this.k);
            } catch (Exception e) {
                xc4.g(e, true);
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
        ofFloat.addUpdateListener(new zm1(this, this.k.getAlpha(), (byte) 5));
        ofFloat.addListener(new dm4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(q33.f);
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
        duration.setInterpolator(q33.f);
        this.z.addUpdateListener(new v94((Object) this, (byte) 11));
        this.z.addListener(new dm4(this, (byte) 1));
        this.z.start();
    }

    public final void r() {
        yg8 yg8Var = this.b;
        if (yg8Var.j()) {
            yg8Var.b();
        } else {
            if (this.L) {
                yg8Var.f(0L);
                this.L = false;
            }
            yg8Var.k();
        }
        l();
        this.a.b.c();
    }

    public final void s() {
        if (this.q == null) {
            return;
        }
        cm4 cm4Var = this.V;
        pm.r(cm4Var);
        if (this.b.j()) {
            this.q.setImageResource(R.drawable.pip_pause_large);
            pm.i3(cm4Var, 500L);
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
        yg8 yg8Var = this.b;
        long duration = yg8Var.getDuration();
        if (duration > 0) {
            this.M = yg8Var.l() / duration;
        }
        this.N = Math.max(this.N, yg8Var.h0());
        this.r.invalidate();
    }

    public final void u() {
        if (this.i) {
            boolean u = this.b.u();
            boolean z = this.j;
            if (u != z) {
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
                eoa eoaVar = this.H;
                if (eoaVar != null) {
                    eoaVar.d();
                    this.I.d();
                }
            }
        }
    }
}
