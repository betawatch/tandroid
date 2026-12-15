// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class jt8 extends FrameLayout implements dh6 {
    public final tf1 E;
    public boolean F;
    public final hb9 G;
    public boolean H;
    public boolean I;
    public v03 J;
    public boolean K;
    public boolean L;
    public final gn M;
    public final gn N;
    public nk2 O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public final Paint a;
    public final boolean b;
    public final ayb c;
    public float d;
    public boolean e;
    public final ht8 f;
    public final ht8 h;
    public final int n;
    public boolean r;
    public float s;
    public final it8 w;
    public ValueAnimator x;
    Path y;

    public jt8(int i, ayb aybVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.y = new Path();
        this.K = true;
        this.M = new gn(this);
        this.N = new gn(this);
        this.P = 0.0f;
        this.n = i;
        tf1 tf1Var = new tf1();
        this.E = tf1Var;
        tf1Var.n = 1.2f;
        tf1Var.k = false;
        tf1Var.m = 4.0f;
        LinearLayout i2 = qs9.i(context, 0);
        ht8 ht8Var = new ht8(this, context, (byte) 0);
        this.f = ht8Var;
        ht8Var.b(0.35f, 350L, f73.h);
        ht8Var.setGravity(17);
        ht8Var.setTextColor(-1);
        ht8Var.setTextSize(bm.M(14.0f));
        ht8Var.setTypeface(bm.o());
        hb9 hb9Var = new hb9(context);
        this.G = hb9Var;
        hb9Var.setColorFilter(-1);
        hb9Var.setVisibility(8);
        it8 it8Var = new it8(this, context);
        this.w = it8Var;
        it8Var.addView(i2, j3f.e(-2, -2, 17));
        int o = hp2.o(-1, sv7.E1);
        it8Var.setBackground(eyb.g0(i, i, i, i, 0, o, o));
        i2.addView(ht8Var, j3f.r(-2, -2, 16));
        i2.addView(hb9Var, j3f.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(it8Var);
        setOutlineProvider(jsc.b);
        byte b = 1;
        setClipToOutline(true);
        t9f.b(this, 0.02f, 1.2f);
        if (z) {
            ht8 ht8Var2 = new ht8(this, context, b);
            this.h = ht8Var2;
            ht8Var2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
            ht8Var2.setGravity(17);
            gzb.U(ht8Var2, eyb.Bi, aybVar);
            ht8Var2.setTextSize(bm.M(14.0f));
            ht8Var2.setTypeface(bm.o());
            ht8Var2.getDrawable().K = true;
            int M = bm.M(8.0f);
            int o2 = hp2.o(-1, sv7.E1);
            ht8Var2.setBackground(eyb.g0(M, M, M, M, 0, o2, o2));
            addView(ht8Var2);
            paint.setColor(eyb.u0(eyb.xi, aybVar));
            this.b = true;
            this.c = aybVar;
            e();
        }
    }

    @Override // dh6
    public final boolean a() {
        return this.Q;
    }

    public final void b(String str, View.OnClickListener onClickListener, boolean z) {
        if (!this.H && z) {
            z = true;
        }
        this.H = true;
        ht8 ht8Var = this.f;
        if (z && ht8Var.c.h()) {
            ht8Var.a();
        }
        ht8Var.c(str, z, true);
        it8 it8Var = this.w;
        it8Var.setContentDescription(str);
        if (this.L) {
            return;
        }
        it8Var.setOnClickListener(onClickListener);
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.r = true;
        this.F = z;
        ht8 ht8Var = this.h;
        ht8Var.c(charSequence, z2, true);
        ht8Var.setContentDescription(charSequence);
        d(z2);
    }

    public final void d(boolean z) {
        ValueAnimator valueAnimator = this.x;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.x.cancel();
        }
        if (!z) {
            this.s = this.r ? 1.0f : 0.0f;
            e();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.r ? 1.0f : 0.0f);
        this.x = ofFloat;
        ofFloat.addUpdateListener(new lf0(this, (byte) 10));
        this.x.addListener(new c48(this, (byte) 25));
        this.x.setDuration(250L);
        this.x.setInterpolator(f73.f);
        this.x.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M;
        v03 v03Var = this.J;
        ht8 ht8Var = this.h;
        if (v03Var != null) {
            u03 u03Var = v03Var.a;
            if (u03Var.g == 0) {
                M = 0;
            } else {
                M = bm.M(11.0f) + u03Var.r;
            }
            float M2 = ((M * 0.85f) + bm.M(3.0f)) / 2.0f;
            gn gnVar = this.M;
            gnVar.e(false, M2);
            float e = (ht8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + bm.M(3.0f);
            gn gnVar2 = this.N;
            gnVar2.e(false, e);
            ht8Var.setTranslationX(-gnVar.c);
            this.J.setTranslationX(gnVar2.c - gnVar.c);
        } else if (ht8Var != null) {
            ht8Var.setTranslationX(0.0f);
        }
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        float f = this.s;
        ayb aybVar = this.c;
        boolean z = this.b;
        int i = this.n;
        Paint paint = this.a;
        if (f != 1.0f || !this.F) {
            boolean z2 = this.e;
            float f2 = this.d;
            if (z2) {
                float f3 = f2 + 0.016f;
                this.d = f3;
                if (f3 > 3.0f) {
                    this.e = false;
                }
            } else {
                float f4 = f2 - 0.016f;
                this.d = f4;
                if (f4 < 1.0f) {
                    this.e = true;
                }
            }
            if (this.K) {
                wt8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                float f5 = i;
                canvas.drawRoundRect(rectF, f5, f5, wt8.d().e());
            } else {
                if (z) {
                    paint.setColor(eyb.u0(eyb.xi, aybVar));
                }
                paint.setAlpha(sv7.d4);
                float f6 = i;
                canvas.drawRoundRect(rectF, f6, f6, paint);
            }
            invalidate();
        }
        boolean z3 = o21.a;
        if (!this.I) {
            int measuredWidth = getMeasuredWidth();
            tf1 tf1Var = this.E;
            tf1Var.f = measuredWidth;
            tf1Var.a(i, canvas, rectF, null);
        }
        if (this.s != 0.0f && this.F) {
            if (z) {
                paint.setColor(eyb.u0(eyb.xi, aybVar));
            }
            paint.setAlpha((int) (this.s * 255.0f));
            if (this.s != 1.0f) {
                this.y.rewind();
                this.y.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, Math.max(getMeasuredWidth(), getMeasuredHeight()) * 1.4f * this.s, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.y);
                float f7 = i;
                canvas.drawRoundRect(rectF, f7, f7, paint);
                canvas.restore();
            } else {
                float f8 = i;
                canvas.drawRoundRect(rectF, f8, f8, paint);
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        float f = this.s;
        ht8 ht8Var = this.h;
        ht8Var.setAlpha(f);
        ht8Var.setTranslationY((1.0f - this.s) * bm.M(12.0f));
        float f2 = 1.0f - this.s;
        it8 it8Var = this.w;
        it8Var.setAlpha(f2);
        it8Var.setTranslationY((-bm.M(12.0f)) * this.s);
        it8Var.setVisibility(this.s == 1.0f ? 4 : 0);
        ht8Var.setVisibility(this.s == 0.0f ? 4 : 0);
        invalidate();
    }

    public hb9 getIconView() {
        return this.G;
    }

    public jo getTextView() {
        return this.f;
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.w.isEnabled();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.w.setEnabled(z);
    }

    public void setFlickerDisabled(boolean z) {
        this.I = z;
        invalidate();
    }

    public void setIcon(int i) {
        hb9 hb9Var = this.G;
        hb9Var.f(i, 24, 24, null);
        tf1 tf1Var = this.E;
        tf1Var.g = 2.0f;
        tf1Var.p = new hl8(this, (byte) 13);
        invalidate();
        hb9Var.setVisibility(0);
    }

    @Override // dh6
    public void setLoading(boolean z) {
        if (this.Q != z) {
            ValueAnimator valueAnimator = this.R;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.R = null;
            }
            float f = this.P;
            this.Q = z;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.R = ofFloat;
            ofFloat.addUpdateListener(new tf6(this, (byte) 22));
            this.R.addListener(new gj4((byte) 24, this, z));
            this.R.setDuration(320L);
            this.R.setInterpolator(f73.h);
            this.R.start();
        }
    }

    public jt8(ayb aybVar, Context context, boolean z) {
        this(bm.M(8.0f), aybVar, context, z);
    }
}
