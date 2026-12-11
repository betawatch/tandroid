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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class fs8 extends FrameLayout implements eg6 {
    public final pf1 E;
    public boolean F;
    public final ca9 G;
    public boolean H;
    public boolean I;
    public i03 J;
    public boolean K;
    public boolean L;
    public final fn M;
    public final fn N;
    public bk2 O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public final Paint a;
    public final boolean b;
    public final ewb c;
    public float d;
    public boolean e;
    public final ds8 f;
    public final ds8 h;
    public final int n;
    public boolean r;
    public float s;
    public final es8 w;
    public ValueAnimator x;
    Path y;

    public fs8(int i, ewb ewbVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.y = new Path();
        this.K = true;
        this.M = new fn(this);
        this.N = new fn(this);
        this.P = 0.0f;
        this.n = i;
        pf1 pf1Var = new pf1();
        this.E = pf1Var;
        pf1Var.n = 1.2f;
        pf1Var.k = false;
        pf1Var.m = 4.0f;
        LinearLayout j = gp9.j(context, 0);
        ds8 ds8Var = new ds8(this, context, (byte) 0);
        this.f = ds8Var;
        ds8Var.b(0.35f, 350L, r63.h);
        ds8Var.setGravity(17);
        ds8Var.setTextColor(-1);
        ds8Var.setTextSize(am.M(14.0f));
        ds8Var.setTypeface(am.o());
        ca9 ca9Var = new ca9(context);
        this.G = ca9Var;
        ca9Var.setColorFilter(-1);
        ca9Var.setVisibility(8);
        es8 es8Var = new es8(this, context);
        this.w = es8Var;
        es8Var.addView(j, b1f.e(-2, -2, 17));
        int o = vo2.o(-1, ru7.E1);
        es8Var.setBackground(jwb.i0(i, i, i, i, 0, o, o));
        j.addView(ds8Var, b1f.r(-2, -2, 16));
        j.addView(ca9Var, b1f.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(es8Var);
        setOutlineProvider(gqc.b);
        byte b = 1;
        setClipToOutline(true);
        n7f.b(this, 0.02f, 1.2f);
        if (z) {
            ds8 ds8Var2 = new ds8(this, context, b);
            this.h = ds8Var2;
            ds8Var2.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
            ds8Var2.setGravity(17);
            hxb.U(ds8Var2, jwb.Hi, ewbVar);
            ds8Var2.setTextSize(am.M(14.0f));
            ds8Var2.setTypeface(am.o());
            ds8Var2.getDrawable().K = true;
            int M = am.M(8.0f);
            int o2 = vo2.o(-1, ru7.E1);
            ds8Var2.setBackground(jwb.i0(M, M, M, M, 0, o2, o2));
            addView(ds8Var2);
            paint.setColor(jwb.w0(jwb.Di, ewbVar));
            this.b = true;
            this.c = ewbVar;
            e();
        }
    }

    @Override // eg6
    public final boolean a() {
        return this.Q;
    }

    public final void b(String str, View.OnClickListener onClickListener, boolean z) {
        if (!this.H && z) {
            z = true;
        }
        this.H = true;
        ds8 ds8Var = this.f;
        if (z && ds8Var.c.h()) {
            ds8Var.a();
        }
        ds8Var.c(str, z, true);
        es8 es8Var = this.w;
        es8Var.setContentDescription(str);
        if (this.L) {
            return;
        }
        es8Var.setOnClickListener(onClickListener);
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.r = true;
        this.F = z;
        ds8 ds8Var = this.h;
        ds8Var.c(charSequence, z2, true);
        ds8Var.setContentDescription(charSequence);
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
        ofFloat.addUpdateListener(new kf0(this, (byte) 10));
        this.x.addListener(new j48(this, (byte) 24));
        this.x.setDuration(250L);
        this.x.setInterpolator(r63.f);
        this.x.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M;
        i03 i03Var = this.J;
        ds8 ds8Var = this.h;
        if (i03Var != null) {
            h03 h03Var = i03Var.a;
            if (h03Var.h == 0) {
                M = 0;
            } else {
                M = am.M(11.0f) + h03Var.s;
            }
            float M2 = ((M * 0.85f) + am.M(3.0f)) / 2.0f;
            fn fnVar = this.M;
            fnVar.e(false, M2);
            float e = (ds8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + am.M(3.0f);
            fn fnVar2 = this.N;
            fnVar2.e(false, e);
            ds8Var.setTranslationX(-fnVar.c);
            this.J.setTranslationX(fnVar2.c - fnVar.c);
        } else if (ds8Var != null) {
            ds8Var.setTranslationX(0.0f);
        }
        RectF rectF = am.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        float f = this.s;
        ewb ewbVar = this.c;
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
                ss8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                float f5 = i;
                canvas.drawRoundRect(rectF, f5, f5, ss8.d().e());
            } else {
                if (z) {
                    paint.setColor(jwb.w0(jwb.Di, ewbVar));
                }
                paint.setAlpha(ru7.d4);
                float f6 = i;
                canvas.drawRoundRect(rectF, f6, f6, paint);
            }
            invalidate();
        }
        boolean z3 = o21.a;
        if (!this.I) {
            int measuredWidth = getMeasuredWidth();
            pf1 pf1Var = this.E;
            pf1Var.f = measuredWidth;
            pf1Var.a(i, canvas, rectF, null);
        }
        if (this.s != 0.0f && this.F) {
            if (z) {
                paint.setColor(jwb.w0(jwb.Di, ewbVar));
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
        ds8 ds8Var = this.h;
        ds8Var.setAlpha(f);
        ds8Var.setTranslationY((1.0f - this.s) * am.M(12.0f));
        float f2 = 1.0f - this.s;
        es8 es8Var = this.w;
        es8Var.setAlpha(f2);
        es8Var.setTranslationY((-am.M(12.0f)) * this.s);
        es8Var.setVisibility(this.s == 1.0f ? 4 : 0);
        ds8Var.setVisibility(this.s == 0.0f ? 4 : 0);
        invalidate();
    }

    public ca9 getIconView() {
        return this.G;
    }

    public io getTextView() {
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
        ca9 ca9Var = this.G;
        ca9Var.f(i, 24, 24, null);
        pf1 pf1Var = this.E;
        pf1Var.g = 2.0f;
        pf1Var.p = new ok8(this, (byte) 11);
        invalidate();
        ca9Var.setVisibility(0);
    }

    @Override // eg6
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
            ofFloat.addUpdateListener(new ue6(this, (byte) 21));
            this.R.addListener(new ri4((byte) 24, this, z));
            this.R.setDuration(320L);
            this.R.setInterpolator(r63.h);
            this.R.start();
        }
    }

    public fs8(ewb ewbVar, Context context, boolean z) {
        this(am.M(8.0f), ewbVar, context, z);
    }
}
