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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ap4 {
    public static final qta W = new qta(new ql4((byte) 8), new ql4((byte) 9));
    public static final qta X = new qta(new ql4((byte) 10), new ql4((byte) 11));
    public int A;
    public int B;
    public float E;
    public float F;
    public jxa G;
    public jxa H;
    public f6a J;
    public boolean K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public boolean R;
    public final gl8 a;
    public final dl8 b;
    public final Activity c;
    public final boolean d;
    public WindowManager e;
    public boolean g;
    public boolean h;
    public boolean i;
    public zo4 j;
    public so4 k;
    public hl8 l;
    public View m;
    public ImageView n;
    public so4 o;
    public ImageView p;
    public yo4 q;
    public xo4 r;
    public ScaleGestureDetector s;
    public kt4 t;
    public boolean u;
    public boolean v;
    public View w;
    public boolean x;
    public ValueAnimator y;
    public boolean z;
    public final WindowManager.LayoutParams f = new WindowManager.LayoutParams();
    public float C = 1.0f;
    public float D = 1.4f;
    public final omc I = new omc(false);
    public final float[] S = new float[2];
    public final qo4 T = new qo4(this, 2);
    public final to4 U = new to4(this, 0 == true ? 1 : 0);
    public final to4 V = new to4(this, 1);

    /* JADX WARN: Multi-variable type inference failed */
    public ap4(gl8 gl8Var, Activity activity) {
        this.a = gl8Var;
        dl8 dl8Var = gl8Var.a;
        this.b = dl8Var;
        this.c = activity;
        this.d = dl8Var.W() == 1;
    }

    public static float e(float f, float f2) {
        return t1f.a(f, n(), (ul.q.y - f2) - n());
    }

    public static int j(float f) {
        Point point = ul.q;
        return (int) (Math.min(point.x, point.y) * (f >= 1.0f ? 0.35f : 0.6f));
    }

    public static void k(RectF rectF, int i, int i2) {
        float f = (i <= 0 || i2 <= 0) ? 0.5625f : i2 / i;
        SharedPreferences sharedPreferences = (SharedPreferences) pm4.V(false).a;
        float f2 = sharedPreferences.getFloat("scale_factor", 1.0f);
        float j = j(f) * f2;
        float j2 = ((int) (j(f) * f)) * f2;
        float f3 = sharedPreferences.getFloat("x", -1.0f);
        float f4 = sharedPreferences.getFloat("y", -1.0f);
        float p = f3 != -1.0f ? p(f3, j) : (ul.q.x - j) - n();
        float e = (f4 != -1.0f ? e(f4, j2) : n()) + ul.m;
        rectF.set(p, e, j + p, j2 + e);
    }

    public static float n() {
        return ul.M(16.0f);
    }

    public static float p(float f, float f2) {
        float f3 = (f2 / 2.0f) + f;
        int i = ul.q.x;
        return f3 >= ((float) i) / 2.0f ? (i - f2) - n() : n();
    }

    public final void a() {
        if (this.h) {
            return;
        }
        boolean z = !this.d && this.b.I() && Settings.canDrawOverlays(this.c);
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
        boolean A = this.b.A();
        this.i = A;
        WindowManager.LayoutParams layoutParams2 = this.f;
        layoutParams2.flags = 520;
        if (A) {
            layoutParams2.flags = 8712;
        }
        layoutParams2.dimAmount = 0.0f;
        layoutParams2.width = this.A;
        layoutParams2.height = this.B;
        layoutParams2.x = (int) this.E;
        layoutParams2.y = (int) this.F;
        try {
            ul.u3(this.e, this.j, layoutParams2);
            this.e.addView(this.j, this.f);
            this.h = true;
            ke3.e("floating window added, overlay=" + this.g);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final boolean b() {
        return (this.N || this.K || this.u || this.s.isInProgress() || !this.R) ? false : true;
    }

    public final boolean c() {
        dl8 dl8Var = this.b;
        if (dl8Var.K0()) {
            return dl8Var.k() != -9223372036854775807L && dl8Var.getDuration() >= 15000;
        }
        return false;
    }

    public final void d() {
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.z) {
            ul.r(this.V);
            this.z = false;
        }
        ul.r(this.U);
        ul.r(this.T);
        xo4 xo4Var = this.r;
        if (xo4Var != null) {
            xo4Var.removeCallbacks(xo4Var.b);
        }
        this.R = false;
        this.u = false;
        this.w = null;
        this.b.Y();
    }

    public final void f(dk8 dk8Var) {
        m();
        hl8 hl8Var = this.l;
        this.l = null;
        if (hl8Var != null) {
            ul.D2(hl8Var);
        }
        View view = this.m;
        if (view != null) {
            ul.D2(view);
            this.m = null;
        }
        dk8Var.run();
        if (hl8Var != null) {
            SurfaceTexture surfaceTexture = hl8Var.a;
            hl8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        zo4 zo4Var = this.j;
        if (zo4Var == null || !zo4Var.isAttachedToWindow()) {
            float f = this.E;
            float f2 = this.F + ul.m;
            rectF.set(f, f2, this.A + f, this.B + f2);
        } else {
            int[] iArr = new int[2];
            this.j.getLocationOnScreen(iArr);
            rectF.set(iArr[0], iArr[1], r1 + this.A, r0 + this.B);
        }
    }

    public final float h() {
        return Math.max(Math.max(0.0f, -this.E), (this.E + this.A) - ul.q.x);
    }

    public final int i() {
        dl8 dl8Var = this.b;
        int Z = dl8Var.Z();
        int x0 = dl8Var.x0();
        return j((Z <= 0 || x0 <= 0) ? 0.5625f : x0 / Z);
    }

    public final void l() {
        if (this.b.g()) {
            this.K = false;
        }
        u();
        s();
        t();
        xo4 xo4Var = this.r;
        if (xo4Var != null) {
            xo4Var.invalidate();
        }
    }

    public final void m() {
        if (this.h) {
            this.h = false;
            try {
                this.e.removeViewImmediate(this.j);
            } catch (Exception e) {
                if4.g(e, true);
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
        float f3 = ul.q.x;
        if (f2 < f3 / 2.0f) {
            f3 = -i;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f3);
        ofFloat.addUpdateListener(new xn1(this, this.j.getAlpha(), (byte) 5));
        ofFloat.addListener(new uo4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(n63.f);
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
        duration.setInterpolator(n63.f);
        this.y.addUpdateListener(new dc4((Object) this, (byte) 10));
        this.y.addListener(new uo4(this, (byte) 1));
        this.y.start();
    }

    public final void r() {
        dl8 dl8Var = this.b;
        if (dl8Var.g()) {
            dl8Var.b();
        } else {
            if (this.K) {
                dl8Var.f(0L);
                this.K = false;
            }
            dl8Var.i();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.p == null) {
            return;
        }
        to4 to4Var = this.U;
        ul.r(to4Var);
        if (this.b.g()) {
            this.p.setImageResource(R.drawable.pip_pause_large);
            ul.f3(to4Var, 500L);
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
        dl8 dl8Var = this.b;
        long duration = dl8Var.getDuration();
        if (duration > 0) {
            this.L = dl8Var.k() / duration;
        }
        this.M = Math.max(this.M, dl8Var.y0());
        this.q.invalidate();
    }

    public final void u() {
        if (this.h) {
            boolean A = this.b.A();
            boolean z = this.i;
            if (A != z) {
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
                jxa jxaVar = this.G;
                if (jxaVar != null) {
                    jxaVar.d();
                    this.H.d();
                }
            }
        }
    }
}
