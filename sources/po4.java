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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class po4 {
    public static final qra W = new qra(new dl4((byte) 8), new dl4((byte) 9));
    public static final qra X = new qra(new dl4((byte) 10), new dl4((byte) 11));
    public int A;
    public int B;
    public float E;
    public float F;
    public mva G;
    public mva H;
    public m4a J;
    public boolean K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public boolean R;
    public final rj8 a;
    public final nj8 b;
    public final Activity c;
    public final boolean d;
    public WindowManager e;
    public boolean g;
    public boolean h;
    public boolean i;
    public oo4 j;
    public ho4 k;
    public sj8 l;
    public View m;
    public ImageView n;
    public ho4 o;
    public ImageView p;
    public no4 q;
    public mo4 r;
    public ScaleGestureDetector s;
    public bo4 t;
    public boolean u;
    public boolean v;
    public View w;
    public boolean x;
    public ValueAnimator y;
    public boolean z;
    public final WindowManager.LayoutParams f = new WindowManager.LayoutParams();
    public float C = 1.0f;
    public float D = 1.4f;
    public final skc I = new skc(false);
    public final float[] S = new float[2];
    public final fo4 T = new fo4(this, 2);
    public final io4 U = new io4(this, 0 == true ? 1 : 0);
    public final io4 V = new io4(this, 1);

    /* JADX WARN: Multi-variable type inference failed */
    public po4(rj8 rj8Var, Activity activity) {
        this.a = rj8Var;
        nj8 nj8Var = rj8Var.a;
        this.b = nj8Var;
        this.c = activity;
        this.d = nj8Var.P() == 1;
    }

    public static float e(float f, float f2) {
        return yze.a(f, n(), (ol.q.y - f2) - n());
    }

    public static int j(float f) {
        Point point = ol.q;
        return (int) (Math.min(point.x, point.y) * (f >= 1.0f ? 0.35f : 0.6f));
    }

    public static void k(RectF rectF, int i, int i2) {
        float f = (i <= 0 || i2 <= 0) ? 0.5625f : i2 / i;
        SharedPreferences sharedPreferences = (SharedPreferences) zo3.F(false).b;
        float f2 = sharedPreferences.getFloat("scale_factor", 1.0f);
        float j = j(f) * f2;
        float j2 = ((int) (j(f) * f)) * f2;
        float f3 = sharedPreferences.getFloat("x", -1.0f);
        float f4 = sharedPreferences.getFloat("y", -1.0f);
        float p = f3 != -1.0f ? p(f3, j) : (ol.q.x - j) - n();
        float e = (f4 != -1.0f ? e(f4, j2) : n()) + ol.m;
        rectF.set(p, e, j + p, j2 + e);
    }

    public static float n() {
        return ol.M(16.0f);
    }

    public static float p(float f, float f2) {
        float f3 = (f2 / 2.0f) + f;
        int i = ol.q.x;
        return f3 >= ((float) i) / 2.0f ? (i - f2) - n() : n();
    }

    public final void a() {
        if (this.h) {
            return;
        }
        boolean z = !this.d && this.b.B() && Settings.canDrawOverlays(this.c);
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
        boolean u = this.b.u();
        this.i = u;
        WindowManager.LayoutParams layoutParams2 = this.f;
        layoutParams2.flags = 520;
        if (u) {
            layoutParams2.flags = 8712;
        }
        layoutParams2.dimAmount = 0.0f;
        layoutParams2.width = this.A;
        layoutParams2.height = this.B;
        layoutParams2.x = (int) this.E;
        layoutParams2.y = (int) this.F;
        try {
            ol.t3(this.e, this.j, layoutParams2);
            this.e.addView(this.j, this.f);
            this.h = true;
            ee3.e("floating window added, overlay=" + this.g);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final boolean b() {
        return (this.N || this.K || this.u || this.s.isInProgress() || !this.R) ? false : true;
    }

    public final boolean c() {
        nj8 nj8Var = this.b;
        if (nj8Var.B0()) {
            return nj8Var.k() != -9223372036854775807L && nj8Var.getDuration() >= 15000;
        }
        return false;
    }

    public final void d() {
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.z) {
            ol.r(this.V);
            this.z = false;
        }
        ol.r(this.U);
        ol.r(this.T);
        mo4 mo4Var = this.r;
        if (mo4Var != null) {
            mo4Var.removeCallbacks(mo4Var.b);
        }
        this.R = false;
        this.u = false;
        this.w = null;
        this.b.R();
    }

    public final void f(u58 u58Var) {
        m();
        sj8 sj8Var = this.l;
        this.l = null;
        if (sj8Var != null) {
            ol.C2(sj8Var);
        }
        View view = this.m;
        if (view != null) {
            ol.C2(view);
            this.m = null;
        }
        u58Var.run();
        if (sj8Var != null) {
            SurfaceTexture surfaceTexture = sj8Var.a;
            sj8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        oo4 oo4Var = this.j;
        if (oo4Var == null || !oo4Var.isAttachedToWindow()) {
            float f = this.E;
            float f2 = this.F + ol.m;
            rectF.set(f, f2, this.A + f, this.B + f2);
        } else {
            int[] iArr = new int[2];
            this.j.getLocationOnScreen(iArr);
            rectF.set(iArr[0], iArr[1], r1 + this.A, r0 + this.B);
        }
    }

    public final float h() {
        return Math.max(Math.max(0.0f, -this.E), (this.E + this.A) - ol.q.x);
    }

    public final int i() {
        nj8 nj8Var = this.b;
        int S = nj8Var.S();
        int o0 = nj8Var.o0();
        return j((S <= 0 || o0 <= 0) ? 0.5625f : o0 / S);
    }

    public final void l() {
        if (this.b.g()) {
            this.K = false;
        }
        u();
        s();
        t();
        mo4 mo4Var = this.r;
        if (mo4Var != null) {
            mo4Var.invalidate();
        }
    }

    public final void m() {
        if (this.h) {
            this.h = false;
            try {
                this.e.removeViewImmediate(this.j);
            } catch (Exception e) {
                ue4.g(e, true);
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
        float f3 = ol.q.x;
        if (f2 < f3 / 2.0f) {
            f3 = -i;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f3);
        ofFloat.addUpdateListener(new rn1(this, this.j.getAlpha(), (byte) 5));
        ofFloat.addListener(new jo4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(j63.f);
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
        duration.setInterpolator(j63.f);
        this.y.addUpdateListener(new xh4((Object) this, (byte) 6));
        this.y.addListener(new jo4(this, (byte) 1));
        this.y.start();
    }

    public final void r() {
        nj8 nj8Var = this.b;
        if (nj8Var.g()) {
            nj8Var.b();
        } else {
            if (this.K) {
                nj8Var.d(0L);
                this.K = false;
            }
            nj8Var.j();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.p == null) {
            return;
        }
        io4 io4Var = this.U;
        ol.r(io4Var);
        if (this.b.g()) {
            this.p.setImageResource(R.drawable.pip_pause_large);
            ol.e3(io4Var, 500L);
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
        nj8 nj8Var = this.b;
        long duration = nj8Var.getDuration();
        if (duration > 0) {
            this.L = nj8Var.k() / duration;
        }
        this.M = Math.max(this.M, nj8Var.q0());
        this.q.invalidate();
    }

    public final void u() {
        if (this.h) {
            boolean u = this.b.u();
            boolean z = this.i;
            if (u != z) {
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
                mva mvaVar = this.G;
                if (mvaVar != null) {
                    mvaVar.d();
                    this.H.d();
                }
            }
        }
    }
}
