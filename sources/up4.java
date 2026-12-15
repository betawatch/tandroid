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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class up4 {
    public static final tva W = new tva(new lm4((byte) 8), new lm4((byte) 9));
    public static final tva X = new tva(new lm4((byte) 10), new lm4((byte) 11));
    public int A;
    public int B;
    public float E;
    public float F;
    public nza G;
    public nza H;
    public b8a J;
    public boolean K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public boolean R;
    public final hn8 a;
    public final en8 b;
    public final Activity c;
    public final boolean d;
    public WindowManager e;
    public boolean g;
    public boolean h;
    public boolean i;
    public tp4 j;
    public np4 k;
    public in8 l;
    public View m;
    public ImageView n;
    public np4 o;
    public ImageView p;
    public ls1 q;
    public sp4 r;
    public ScaleGestureDetector s;
    public yl4 t;
    public boolean u;
    public boolean v;
    public View w;
    public boolean x;
    public ValueAnimator y;
    public boolean z;
    public final WindowManager.LayoutParams f = new WindowManager.LayoutParams();
    public float C = 1.0f;
    public float D = 1.4f;
    public final cpc I = new cpc(false);
    public final float[] S = new float[2];
    public final lp4 T = new lp4(this, 2);
    public final op4 U = new op4(this, 0 == true ? 1 : 0);
    public final op4 V = new op4(this, 1);

    /* JADX WARN: Multi-variable type inference failed */
    public up4(hn8 hn8Var, Activity activity) {
        this.a = hn8Var;
        en8 en8Var = hn8Var.a;
        this.b = en8Var;
        this.c = activity;
        this.d = en8Var.L0() == 1;
    }

    public static float e(float f, float f2) {
        return o4f.a(f, n(), (bm.q.y - f2) - n());
    }

    public static int j(float f) {
        Point point = bm.q;
        return (int) (Math.min(point.x, point.y) * (f >= 1.0f ? 0.35f : 0.6f));
    }

    public static void k(RectF rectF, int i, int i2) {
        float f = (i <= 0 || i2 <= 0) ? 0.5625f : i2 / i;
        SharedPreferences sharedPreferences = (SharedPreferences) pd3.z(false).b;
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
        boolean z = !this.d && this.b.S() && Settings.canDrawOverlays(this.c);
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
        boolean F = this.b.F();
        this.i = F;
        WindowManager.LayoutParams layoutParams2 = this.f;
        layoutParams2.flags = 520;
        if (F) {
            layoutParams2.flags = 8712;
        }
        layoutParams2.dimAmount = 0.0f;
        layoutParams2.width = this.A;
        layoutParams2.height = this.B;
        layoutParams2.x = (int) this.E;
        layoutParams2.y = (int) this.F;
        try {
            bm.v3(this.e, this.j, layoutParams2);
            this.e.addView(this.j, this.f);
            this.h = true;
            bf3.h("floating window added, overlay=" + this.g);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final boolean b() {
        return (this.N || this.K || this.u || this.s.isInProgress() || !this.R) ? false : true;
    }

    public final boolean c() {
        en8 en8Var = this.b;
        if (en8Var.C2()) {
            return en8Var.n() != -9223372036854775807L && en8Var.getDuration() >= 15000;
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
        sp4 sp4Var = this.r;
        if (sp4Var != null) {
            sp4Var.removeCallbacks(sp4Var.b);
        }
        this.R = false;
        this.u = false;
        this.w = null;
        this.b.P0();
    }

    public final void f(hl8 hl8Var) {
        m();
        in8 in8Var = this.l;
        this.l = null;
        if (in8Var != null) {
            bm.E2(in8Var);
        }
        View view = this.m;
        if (view != null) {
            bm.E2(view);
            this.m = null;
        }
        hl8Var.run();
        if (in8Var != null) {
            SurfaceTexture surfaceTexture = in8Var.a;
            in8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        tp4 tp4Var = this.j;
        if (tp4Var == null || !tp4Var.isAttachedToWindow()) {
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
        en8 en8Var = this.b;
        int U0 = en8Var.U0();
        int R1 = en8Var.R1();
        return j((U0 <= 0 || R1 <= 0) ? 0.5625f : R1 / U0);
    }

    public final void l() {
        if (this.b.k()) {
            this.K = false;
        }
        u();
        s();
        t();
        sp4 sp4Var = this.r;
        if (sp4Var != null) {
            sp4Var.invalidate();
        }
    }

    public final void m() {
        if (this.h) {
            this.h = false;
            try {
                this.e.removeViewImmediate(this.j);
            } catch (Exception e) {
                cg4.g(e, true);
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
        ofFloat.addUpdateListener(new yn1(this, this.j.getAlpha(), (byte) 5));
        ofFloat.addListener(new pp4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(f73.f);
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
        duration.setInterpolator(f73.f);
        this.y.addUpdateListener(new nd4((Object) this, (byte) 9));
        this.y.addListener(new pp4(this, (byte) 1));
        this.y.start();
    }

    public final void r() {
        en8 en8Var = this.b;
        if (en8Var.k()) {
            en8Var.f();
        } else {
            if (this.K) {
                en8Var.g(0L);
                this.K = false;
            }
            en8Var.l();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.p == null) {
            return;
        }
        op4 op4Var = this.U;
        bm.r(op4Var);
        if (this.b.k()) {
            this.p.setImageResource(R.drawable.pip_pause_large);
            bm.g3(op4Var, 500L);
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
        en8 en8Var = this.b;
        long duration = en8Var.getDuration();
        if (duration > 0) {
            this.L = en8Var.n() / duration;
        }
        this.M = Math.max(this.M, en8Var.Z1());
        this.q.invalidate();
    }

    public final void u() {
        if (this.h) {
            boolean F = this.b.F();
            boolean z = this.i;
            if (F != z) {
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
                nza nzaVar = this.G;
                if (nzaVar != null) {
                    nzaVar.d();
                    this.H.d();
                }
            }
        }
    }
}
