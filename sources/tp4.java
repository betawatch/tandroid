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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class tp4 {
    public static final uxa W = new uxa(new nm4((byte) 7), new nm4((byte) 8));
    public static final uxa X = new uxa(new nm4((byte) 9), new nm4((byte) 10));
    public int A;
    public int B;
    public float E;
    public float F;
    public l1b G;
    public l1b H;
    public y9a J;
    public boolean K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public boolean R;
    public final zo8 a;
    public final wo8 b;
    public final Activity c;
    public final boolean d;
    public WindowManager e;
    public boolean g;
    public boolean h;
    public boolean i;
    public sp4 j;
    public lp4 k;
    public ap8 l;
    public View m;
    public ImageView n;
    public lp4 o;
    public ImageView p;
    public es1 q;
    public rp4 r;
    public ScaleGestureDetector s;
    public gm3 t;
    public boolean u;
    public boolean v;
    public View w;
    public boolean x;
    public ValueAnimator y;
    public boolean z;
    public final WindowManager.LayoutParams f = new WindowManager.LayoutParams();
    public float C = 1.0f;
    public float D = 1.4f;
    public final jsc I = new jsc(false);
    public final float[] S = new float[2];
    public final jp4 T = new jp4(this, 2);
    public final mp4 U = new mp4(this, 0 == true ? 1 : 0);
    public final mp4 V = new mp4(this, 1);

    /* JADX WARN: Multi-variable type inference failed */
    public tp4(zo8 zo8Var, Activity activity) {
        this.a = zo8Var;
        wo8 wo8Var = zo8Var.a;
        this.b = wo8Var;
        this.c = activity;
        this.d = wo8Var.S() == 1;
    }

    public static float e(float f, float f2) {
        return t7f.a(f, n(), (bm.q.y - f2) - n());
    }

    public static int j(float f) {
        Point point = bm.q;
        return (int) (Math.min(point.x, point.y) * (f >= 1.0f ? 0.35f : 0.6f));
    }

    public static void k(RectF rectF, int i, int i2) {
        float f = (i <= 0 || i2 <= 0) ? 0.5625f : i2 / i;
        SharedPreferences sharedPreferences = qp4.b(false).a;
        float f2 = sharedPreferences.getFloat("scale_factor", 1.0f);
        float j = j(f) * f2;
        float j2 = ((int) (j(f) * f)) * f2;
        float f3 = sharedPreferences.getFloat("x", -1.0f);
        float f4 = sharedPreferences.getFloat("y", -1.0f);
        float p = f3 != -1.0f ? p(f3, j) : (bm.q.x - j) - n();
        float e = (f4 != -1.0f ? e(f4, j2) : n()) + bm.m;
        rectF.set(p, e, j + p, j2 + e);
    }

    public static float n() {
        return bm.M(16.0f);
    }

    public static float p(float f, float f2) {
        float f3 = (f2 / 2.0f) + f;
        int i = bm.q.x;
        return f3 >= ((float) i) / 2.0f ? (i - f2) - n() : n();
    }

    public final void a() {
        if (this.h) {
            return;
        }
        boolean z = !this.d && this.b.C() && Settings.canDrawOverlays(this.c);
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
        boolean t = this.b.t();
        this.i = t;
        WindowManager.LayoutParams layoutParams2 = this.f;
        layoutParams2.flags = 520;
        if (t) {
            layoutParams2.flags = 8712;
        }
        layoutParams2.dimAmount = 0.0f;
        layoutParams2.width = this.A;
        layoutParams2.height = this.B;
        layoutParams2.x = (int) this.E;
        layoutParams2.y = (int) this.F;
        try {
            bm.w3(this.e, this.j, layoutParams2);
            this.e.addView(this.j, this.f);
            this.h = true;
            xe3.e("floating window added, overlay=" + this.g);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final boolean b() {
        return (this.N || this.K || this.u || this.s.isInProgress() || !this.R) ? false : true;
    }

    public final boolean c() {
        wo8 wo8Var = this.b;
        if (wo8Var.x0()) {
            return wo8Var.k() != -9223372036854775807L && wo8Var.getDuration() >= 15000;
        }
        return false;
    }

    public final void d() {
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.z) {
            bm.r(this.V);
            this.z = false;
        }
        bm.r(this.U);
        bm.r(this.T);
        rp4 rp4Var = this.r;
        if (rp4Var != null) {
            rp4Var.removeCallbacks(rp4Var.b);
        }
        this.R = false;
        this.u = false;
        this.w = null;
        this.b.V();
    }

    public final void f(zm8 zm8Var) {
        m();
        ap8 ap8Var = this.l;
        this.l = null;
        if (ap8Var != null) {
            bm.F2(ap8Var);
        }
        View view = this.m;
        if (view != null) {
            bm.F2(view);
            this.m = null;
        }
        zm8Var.run();
        if (ap8Var != null) {
            SurfaceTexture surfaceTexture = ap8Var.a;
            ap8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        sp4 sp4Var = this.j;
        if (sp4Var == null || !sp4Var.isAttachedToWindow()) {
            float f = this.E;
            float f2 = this.F + bm.m;
            rectF.set(f, f2, this.A + f, this.B + f2);
        } else {
            int[] iArr = new int[2];
            this.j.getLocationOnScreen(iArr);
            rectF.set(iArr[0], iArr[1], r1 + this.A, r0 + this.B);
        }
    }

    public final float h() {
        return Math.max(Math.max(0.0f, -this.E), (this.E + this.A) - bm.q.x);
    }

    public final int i() {
        wo8 wo8Var = this.b;
        int X2 = wo8Var.X();
        int n0 = wo8Var.n0();
        return j((X2 <= 0 || n0 <= 0) ? 0.5625f : n0 / X2);
    }

    public final void l() {
        if (this.b.i()) {
            this.K = false;
        }
        u();
        s();
        t();
        rp4 rp4Var = this.r;
        if (rp4Var != null) {
            rp4Var.invalidate();
        }
    }

    public final void m() {
        if (this.h) {
            this.h = false;
            try {
                this.e.removeViewImmediate(this.j);
            } catch (Exception e) {
                zf4.g(e, true);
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
        float f3 = bm.q.x;
        if (f2 < f3 / 2.0f) {
            f3 = -i;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f3);
        ofFloat.addUpdateListener(new un1(this, this.j.getAlpha(), (byte) 5));
        ofFloat.addListener(new np4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(a73.f);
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
        duration.setInterpolator(a73.f);
        this.y.addUpdateListener(new kd4((Object) this, (byte) 9));
        this.y.addListener(new np4(this, (byte) 1));
        this.y.start();
    }

    public final void r() {
        wo8 wo8Var = this.b;
        if (wo8Var.i()) {
            wo8Var.c();
        } else {
            if (this.K) {
                wo8Var.d(0L);
                this.K = false;
            }
            wo8Var.j();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.p == null) {
            return;
        }
        mp4 mp4Var = this.U;
        bm.r(mp4Var);
        if (this.b.i()) {
            this.p.setImageResource(R.drawable.pip_pause_large);
            bm.h3(mp4Var, 500L);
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
        wo8 wo8Var = this.b;
        long duration = wo8Var.getDuration();
        if (duration > 0) {
            this.L = wo8Var.k() / duration;
        }
        this.M = Math.max(this.M, wo8Var.o0());
        this.q.invalidate();
    }

    public final void u() {
        if (this.h) {
            boolean t = this.b.t();
            boolean z = this.i;
            if (t != z) {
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
                l1b l1bVar = this.G;
                if (l1bVar != null) {
                    l1bVar.d();
                    this.H.d();
                }
            }
        }
    }
}
