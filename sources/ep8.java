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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class ep8 extends FrameLayout implements qd6 {
    public final te1 E;
    public boolean F;
    public final u69 G;
    public boolean H;
    public boolean I;
    public iz2 J;
    public boolean K;
    public boolean L;
    public final lm M;
    public final lm N;
    public fj2 O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public final Paint a;
    public final boolean b;
    public final ysb c;
    public float d;
    public boolean e;
    public final cp8 f;
    public final cp8 h;
    public final int n;
    public boolean r;
    public float s;
    public final dp8 w;
    public ValueAnimator x;
    Path y;

    public ep8(int i, ysb ysbVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.y = new Path();
        this.K = true;
        this.M = new lm(this);
        this.N = new lm(this);
        this.P = 0.0f;
        this.n = i;
        te1 te1Var = new te1();
        this.E = te1Var;
        te1Var.n = 1.2f;
        te1Var.k = false;
        te1Var.m = 4.0f;
        LinearLayout i2 = mm9.i(context, 0);
        cp8 cp8Var = new cp8(this, context, (byte) 0);
        this.f = cp8Var;
        cp8Var.b(0.35f, 350L, q53.h);
        cp8Var.setGravity(17);
        cp8Var.setTextColor(-1);
        cp8Var.setTextSize(gl.M(14.0f));
        cp8Var.setTypeface(gl.o());
        u69 u69Var = new u69(context);
        this.G = u69Var;
        u69Var.setColorFilter(-1);
        u69Var.setVisibility(8);
        dp8 dp8Var = new dp8(this, context);
        this.w = dp8Var;
        dp8Var.addView(i2, uxe.e(-2, -2, 17));
        int o = yn2.o(-1, nr7.E1);
        dp8Var.setBackground(ctb.i0(i, i, i, i, 0, o, o));
        i2.addView(cp8Var, uxe.r(-2, -2, 16));
        i2.addView(u69Var, uxe.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(dp8Var);
        setOutlineProvider(bnc.b);
        byte b = 1;
        setClipToOutline(true);
        f4f.b(this, 0.02f, 1.2f);
        if (z) {
            cp8 cp8Var2 = new cp8(this, context, b);
            this.h = cp8Var2;
            cp8Var2.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
            cp8Var2.setGravity(17);
            aub.U(cp8Var2, ctb.Ji, ysbVar);
            cp8Var2.setTextSize(gl.M(14.0f));
            cp8Var2.setTypeface(gl.o());
            cp8Var2.getDrawable().K = true;
            int M = gl.M(8.0f);
            int o2 = yn2.o(-1, nr7.E1);
            cp8Var2.setBackground(ctb.i0(M, M, M, M, 0, o2, o2));
            addView(cp8Var2);
            paint.setColor(ctb.v0(ctb.Fi, ysbVar));
            this.b = true;
            this.c = ysbVar;
            e();
        }
    }

    @Override // qd6
    public final boolean a() {
        return this.Q;
    }

    public final void b(String str, View.OnClickListener onClickListener, boolean z) {
        if (!this.H && z) {
            z = true;
        }
        this.H = true;
        cp8 cp8Var = this.f;
        if (z && cp8Var.c.h()) {
            cp8Var.a();
        }
        cp8Var.c(str, z, true);
        dp8 dp8Var = this.w;
        dp8Var.setContentDescription(str);
        if (this.L) {
            return;
        }
        dp8Var.setOnClickListener(onClickListener);
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.r = true;
        this.F = z;
        cp8 cp8Var = this.h;
        cp8Var.c(charSequence, z2, true);
        cp8Var.setContentDescription(charSequence);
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
        ofFloat.addUpdateListener(new me0(this, (byte) 10));
        this.x.addListener(new ta8(this, (byte) 18));
        this.x.setDuration(250L);
        this.x.setInterpolator(q53.f);
        this.x.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M;
        iz2 iz2Var = this.J;
        cp8 cp8Var = this.h;
        if (iz2Var != null) {
            hz2 hz2Var = iz2Var.a;
            if (hz2Var.h == 0) {
                M = 0;
            } else {
                M = gl.M(11.0f) + hz2Var.s;
            }
            float M2 = ((M * 0.85f) + gl.M(3.0f)) / 2.0f;
            lm lmVar = this.M;
            lmVar.e(false, M2);
            float e = (cp8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + gl.M(3.0f);
            lm lmVar2 = this.N;
            lmVar2.e(false, e);
            cp8Var.setTranslationX(-lmVar.c);
            this.J.setTranslationX(lmVar2.c - lmVar.c);
        } else if (cp8Var != null) {
            cp8Var.setTranslationX(0.0f);
        }
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        float f = this.s;
        ysb ysbVar = this.c;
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
                rp8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                float f5 = i;
                canvas.drawRoundRect(rectF, f5, f5, rp8.d().e());
            } else {
                if (z) {
                    paint.setColor(ctb.v0(ctb.Fi, ysbVar));
                }
                paint.setAlpha(nr7.d4);
                float f6 = i;
                canvas.drawRoundRect(rectF, f6, f6, paint);
            }
            invalidate();
        }
        boolean z3 = r11.a;
        if (!this.I) {
            int measuredWidth = getMeasuredWidth();
            te1 te1Var = this.E;
            te1Var.f = measuredWidth;
            te1Var.a(i, canvas, rectF, null);
        }
        if (this.s != 0.0f && this.F) {
            if (z) {
                paint.setColor(ctb.v0(ctb.Fi, ysbVar));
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
        cp8 cp8Var = this.h;
        cp8Var.setAlpha(f);
        cp8Var.setTranslationY((1.0f - this.s) * gl.M(12.0f));
        float f2 = 1.0f - this.s;
        dp8 dp8Var = this.w;
        dp8Var.setAlpha(f2);
        dp8Var.setTranslationY((-gl.M(12.0f)) * this.s);
        dp8Var.setVisibility(this.s == 1.0f ? 4 : 0);
        cp8Var.setVisibility(this.s == 0.0f ? 4 : 0);
        invalidate();
    }

    public u69 getIconView() {
        return this.G;
    }

    public hn getTextView() {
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
        u69 u69Var = this.G;
        u69Var.f(i, 24, 24, null);
        te1 te1Var = this.E;
        te1Var.g = 2.0f;
        te1Var.p = new dl8(this, (byte) 2);
        invalidate();
        u69Var.setVisibility(0);
    }

    @Override // qd6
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
            ofFloat.addUpdateListener(new vs7(this, (byte) 15));
            this.R.addListener(new fh4((byte) 24, this, z));
            this.R.setDuration(320L);
            this.R.setInterpolator(q53.h);
            this.R.start();
        }
    }

    public ep8(ysb ysbVar, Context context, boolean z) {
        this(gl.M(8.0f), ysbVar, context, z);
    }
}
