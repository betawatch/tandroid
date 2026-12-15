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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class lt8 extends FrameLayout implements fh6 {
    public final tf1 E;
    public boolean F;
    public final jb9 G;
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
    public final cyb c;
    public float d;
    public boolean e;
    public final jt8 f;
    public final jt8 h;
    public final int n;
    public boolean r;
    public float s;
    public final kt8 w;
    public ValueAnimator x;
    Path y;

    public lt8(int i, cyb cybVar, Context context, boolean z) {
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
        LinearLayout i2 = ss9.i(context, 0);
        jt8 jt8Var = new jt8(this, context, (byte) 0);
        this.f = jt8Var;
        jt8Var.b(0.35f, 350L, f73.h);
        jt8Var.setGravity(17);
        jt8Var.setTextColor(-1);
        jt8Var.setTextSize(bm.M(14.0f));
        jt8Var.setTypeface(bm.o());
        jb9 jb9Var = new jb9(context);
        this.G = jb9Var;
        jb9Var.setColorFilter(-1);
        jb9Var.setVisibility(8);
        kt8 kt8Var = new kt8(this, context);
        this.w = kt8Var;
        kt8Var.addView(i2, l3f.e(-2, -2, 17));
        int o = hp2.o(-1, uv7.E1);
        kt8Var.setBackground(gyb.g0(i, i, i, i, 0, o, o));
        i2.addView(jt8Var, l3f.r(-2, -2, 16));
        i2.addView(jb9Var, l3f.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(kt8Var);
        setOutlineProvider(lsc.b);
        byte b = 1;
        setClipToOutline(true);
        v9f.b(this, 0.02f, 1.2f);
        if (z) {
            jt8 jt8Var2 = new jt8(this, context, b);
            this.h = jt8Var2;
            jt8Var2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
            jt8Var2.setGravity(17);
            izb.U(jt8Var2, gyb.Bi, cybVar);
            jt8Var2.setTextSize(bm.M(14.0f));
            jt8Var2.setTypeface(bm.o());
            jt8Var2.getDrawable().K = true;
            int M = bm.M(8.0f);
            int o2 = hp2.o(-1, uv7.E1);
            jt8Var2.setBackground(gyb.g0(M, M, M, M, 0, o2, o2));
            addView(jt8Var2);
            paint.setColor(gyb.u0(gyb.xi, cybVar));
            this.b = true;
            this.c = cybVar;
            e();
        }
    }

    @Override // fh6
    public final boolean a() {
        return this.Q;
    }

    public final void b(String str, View.OnClickListener onClickListener, boolean z) {
        if (!this.H && z) {
            z = true;
        }
        this.H = true;
        jt8 jt8Var = this.f;
        if (z && jt8Var.c.h()) {
            jt8Var.a();
        }
        jt8Var.c(str, z, true);
        kt8 kt8Var = this.w;
        kt8Var.setContentDescription(str);
        if (this.L) {
            return;
        }
        kt8Var.setOnClickListener(onClickListener);
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.r = true;
        this.F = z;
        jt8 jt8Var = this.h;
        jt8Var.c(charSequence, z2, true);
        jt8Var.setContentDescription(charSequence);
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
        this.x.addListener(new e48(this, (byte) 25));
        this.x.setDuration(250L);
        this.x.setInterpolator(f73.f);
        this.x.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M;
        v03 v03Var = this.J;
        jt8 jt8Var = this.h;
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
            float e = (jt8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + bm.M(3.0f);
            gn gnVar2 = this.N;
            gnVar2.e(false, e);
            jt8Var.setTranslationX(-gnVar.c);
            this.J.setTranslationX(gnVar2.c - gnVar.c);
        } else if (jt8Var != null) {
            jt8Var.setTranslationX(0.0f);
        }
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        float f = this.s;
        cyb cybVar = this.c;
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
                yt8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                float f5 = i;
                canvas.drawRoundRect(rectF, f5, f5, yt8.d().e());
            } else {
                if (z) {
                    paint.setColor(gyb.u0(gyb.xi, cybVar));
                }
                paint.setAlpha(uv7.d4);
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
                paint.setColor(gyb.u0(gyb.xi, cybVar));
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
        jt8 jt8Var = this.h;
        jt8Var.setAlpha(f);
        jt8Var.setTranslationY((1.0f - this.s) * bm.M(12.0f));
        float f2 = 1.0f - this.s;
        kt8 kt8Var = this.w;
        kt8Var.setAlpha(f2);
        kt8Var.setTranslationY((-bm.M(12.0f)) * this.s);
        kt8Var.setVisibility(this.s == 1.0f ? 4 : 0);
        jt8Var.setVisibility(this.s == 0.0f ? 4 : 0);
        invalidate();
    }

    public jb9 getIconView() {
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
        jb9 jb9Var = this.G;
        jb9Var.f(i, 24, 24, null);
        tf1 tf1Var = this.E;
        tf1Var.g = 2.0f;
        tf1Var.p = new il8(this, (byte) 14);
        invalidate();
        jb9Var.setVisibility(0);
    }

    @Override // fh6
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
            ofFloat.addUpdateListener(new vf6(this, (byte) 22));
            this.R.addListener(new gj4((byte) 24, this, z));
            this.R.setDuration(320L);
            this.R.setInterpolator(f73.h);
            this.R.start();
        }
    }

    public lt8(cyb cybVar, Context context, boolean z) {
        this(bm.M(8.0f), cybVar, context, z);
    }
}
