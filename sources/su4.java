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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class su4 {
    public static final m5b X = new m5b(new jr4((byte) 12), new jr4((byte) 13));
    public static final m5b Y = new m5b(new jr4((byte) 14), new jr4((byte) 15));
    public boolean A;
    public int B;
    public int C;
    public float F;
    public float G;
    public g9b H;
    public g9b I;
    public lha K;
    public boolean L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public AnimatorSet R;
    public boolean S;
    public final mu4 V;
    public final lv8 a;
    public final iv8 b;
    public final Activity c;
    public final boolean d;
    public final boolean e;
    public WindowManager f;
    public boolean h;
    public boolean i;
    public boolean j;
    public ru4 k;
    public lu4 l;
    public mv8 m;
    public View n;
    public ImageView o;
    public lu4 p;
    public ImageView q;
    public dd r;
    public qu4 s;
    public ScaleGestureDetector t;
    public oo4 u;
    public boolean v;
    public boolean w;
    public View x;
    public boolean y;
    public ValueAnimator z;
    public final WindowManager.LayoutParams g = new WindowManager.LayoutParams();
    public float D = 1.0f;
    public float E = 1.4f;
    public final t0d J = new t0d(false);
    public final float[] T = new float[2];
    public final ju4 U = new ju4(this, 2);
    public final mu4 W = new mu4(this, 1);

    public su4(lv8 lv8Var, Activity activity) {
        boolean z = false;
        z = false;
        this.V = new mu4(this, z ? (byte) 1 : (byte) 0);
        this.a = lv8Var;
        iv8 iv8Var = lv8Var.a;
        this.b = iv8Var;
        this.c = activity;
        boolean z2 = iv8Var.T() == 1;
        this.d = z2;
        if (z2 && iv8Var.A0()) {
            z = true;
        }
        this.e = z;
    }

    public static float e(float f, float f2) {
        return qhf.a(f, n(), (cn.q.y - f2) - n());
    }

    public static int j(float f) {
        Point point = cn.q;
        return (int) (Math.min(point.x, point.y) * (f >= 1.0f ? 0.35f : 0.6f));
    }

    public static void k(RectF rectF, int i, int i2) {
        float f = (i <= 0 || i2 <= 0) ? 0.5625f : i2 / i;
        SharedPreferences sharedPreferences = (SharedPreferences) up4.A(false).b;
        float f2 = sharedPreferences.getFloat("scale_factor", 1.0f);
        float j = j(f) * f2;
        float j2 = ((int) (j(f) * f)) * f2;
        float f3 = sharedPreferences.getFloat("x", -1.0f);
        float f4 = sharedPreferences.getFloat("y", -1.0f);
        float p = f3 != -1.0f ? p(f3, j) : (cn.q.x - j) - n();
        float e = (f4 != -1.0f ? e(f4, j2) : n()) + cn.m;
        rectF.set(p, e, j + p, j2 + e);
    }

    public static float n() {
        return cn.M(16.0f);
    }

    public static float p(float f, float f2) {
        float f3 = (f2 / 2.0f) + f;
        int i = cn.q.x;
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
        boolean s = this.b.s();
        this.j = s;
        WindowManager.LayoutParams layoutParams2 = this.g;
        layoutParams2.flags = 520;
        if (s) {
            layoutParams2.flags = 8712;
        }
        layoutParams2.dimAmount = 0.0f;
        layoutParams2.width = this.B;
        layoutParams2.height = this.C;
        layoutParams2.x = (int) this.F;
        layoutParams2.y = (int) this.G;
        try {
            cn.w3(this.f, this.k, layoutParams2);
            this.f.addView(this.k, this.g);
            this.i = true;
            zh3.e("floating window added, overlay=" + this.h);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final boolean b() {
        return (this.O || this.L || this.v || this.t.isInProgress() || !this.S) ? false : true;
    }

    public final boolean c() {
        iv8 iv8Var = this.b;
        if (iv8Var.E0()) {
            return iv8Var.k() != -9223372036854775807L && iv8Var.getDuration() >= 15000;
        }
        return false;
    }

    public final void d() {
        ValueAnimator valueAnimator = this.z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.A) {
            cn.r(this.W);
            this.A = false;
        }
        cn.r(this.V);
        cn.r(this.U);
        qu4 qu4Var = this.s;
        if (qu4Var != null) {
            qu4Var.removeCallbacks(qu4Var.c);
        }
        this.S = false;
        this.v = false;
        this.x = null;
        this.b.W();
    }

    public final void f(aq8 aq8Var) {
        m();
        mv8 mv8Var = this.m;
        this.m = null;
        if (mv8Var != null) {
            cn.F2(mv8Var);
        }
        View view = this.n;
        if (view != null) {
            cn.F2(view);
            this.n = null;
        }
        aq8Var.run();
        if (mv8Var != null) {
            SurfaceTexture surfaceTexture = mv8Var.a;
            mv8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        ru4 ru4Var = this.k;
        if (ru4Var == null || !ru4Var.isAttachedToWindow()) {
            float f = this.F;
            float f2 = this.G + cn.m;
            rectF.set(f, f2, this.B + f, this.C + f2);
        } else {
            int[] iArr = new int[2];
            this.k.getLocationOnScreen(iArr);
            rectF.set(iArr[0], iArr[1], r1 + this.B, r0 + this.C);
        }
    }

    public final float h() {
        return Math.max(Math.max(0.0f, -this.F), (this.F + this.B) - cn.q.x);
    }

    public final int i() {
        iv8 iv8Var = this.b;
        int Y2 = iv8Var.Y();
        int p0 = iv8Var.p0();
        return j((Y2 <= 0 || p0 <= 0) ? 0.5625f : p0 / Y2);
    }

    public final void l() {
        if (this.b.g()) {
            this.L = false;
        }
        u();
        s();
        t();
        qu4 qu4Var = this.s;
        if (qu4Var != null) {
            qu4Var.invalidate();
        }
    }

    public final void m() {
        if (this.i) {
            this.i = false;
            try {
                this.f.removeViewImmediate(this.k);
            } catch (Exception e) {
                tk4.g(e, true);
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
        float f3 = cn.q.x;
        if (f2 < f3 / 2.0f) {
            f3 = -i;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f3);
        ofFloat.addUpdateListener(new rp1(this, this.k.getAlpha(), (byte) 5));
        ofFloat.addListener(new nu4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(m93.f);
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
        duration.setInterpolator(m93.f);
        this.z.addUpdateListener(new nh4((Object) this, (byte) 11));
        this.z.addListener(new nu4(this, (byte) 1));
        this.z.start();
    }

    public final void r() {
        iv8 iv8Var = this.b;
        if (iv8Var.g()) {
            iv8Var.a();
        } else {
            if (this.L) {
                iv8Var.c(0L);
                this.L = false;
            }
            iv8Var.i();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.q == null) {
            return;
        }
        mu4 mu4Var = this.V;
        cn.r(mu4Var);
        if (this.b.g()) {
            this.q.setImageResource(R.drawable.pip_pause_large);
            cn.h3(mu4Var, 500L);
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
        iv8 iv8Var = this.b;
        long duration = iv8Var.getDuration();
        if (duration > 0) {
            this.M = iv8Var.k() / duration;
        }
        this.N = Math.max(this.N, iv8Var.t0());
        this.r.invalidate();
    }

    public final void u() {
        if (this.i) {
            boolean s = this.b.s();
            boolean z = this.j;
            if (s != z) {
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
                g9b g9bVar = this.H;
                if (g9bVar != null) {
                    g9bVar.d();
                    this.I.d();
                }
            }
        }
    }
}
