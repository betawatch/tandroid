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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class tp8 extends FrameLayout implements je6 {
    public final gf1 E;
    public boolean F;
    public final n79 G;
    public boolean H;
    public boolean I;
    public b03 J;
    public boolean K;
    public boolean L;
    public final tm M;
    public final tm N;
    public sj2 O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public final Paint a;
    public final boolean b;
    public final rtb c;
    public float d;
    public boolean e;
    public final rp8 f;
    public final rp8 h;
    public final int n;
    public boolean r;
    public float s;
    public final sp8 w;
    public ValueAnimator x;
    Path y;

    public tp8(int i, rtb rtbVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.y = new Path();
        this.K = true;
        this.M = new tm(this);
        this.N = new tm(this);
        this.P = 0.0f;
        this.n = i;
        gf1 gf1Var = new gf1();
        this.E = gf1Var;
        gf1Var.n = 1.2f;
        gf1Var.k = false;
        gf1Var.m = 4.0f;
        LinearLayout j = cn9.j(context, 0);
        rp8 rp8Var = new rp8(this, context, (byte) 0);
        this.f = rp8Var;
        rp8Var.b(0.35f, 350L, j63.h);
        rp8Var.setGravity(17);
        rp8Var.setTextColor(-1);
        rp8Var.setTextSize(ol.M(14.0f));
        rp8Var.setTypeface(ol.o());
        n79 n79Var = new n79(context);
        this.G = n79Var;
        n79Var.setColorFilter(-1);
        n79Var.setVisibility(8);
        sp8 sp8Var = new sp8(this, context);
        this.w = sp8Var;
        sp8Var.addView(j, sye.e(-2, -2, 17));
        int o = lo2.o(-1, ds7.E1);
        sp8Var.setBackground(wtb.i0(i, i, i, i, 0, o, o));
        j.addView(rp8Var, sye.r(-2, -2, 16));
        j.addView(n79Var, sye.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(sp8Var);
        setOutlineProvider(znc.b);
        byte b = 1;
        setClipToOutline(true);
        d5f.b(this, 0.02f, 1.2f);
        if (z) {
            rp8 rp8Var2 = new rp8(this, context, b);
            this.h = rp8Var2;
            rp8Var2.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
            rp8Var2.setGravity(17);
            uub.U(rp8Var2, wtb.Ji, rtbVar);
            rp8Var2.setTextSize(ol.M(14.0f));
            rp8Var2.setTypeface(ol.o());
            rp8Var2.getDrawable().K = true;
            int M = ol.M(8.0f);
            int o2 = lo2.o(-1, ds7.E1);
            rp8Var2.setBackground(wtb.i0(M, M, M, M, 0, o2, o2));
            addView(rp8Var2);
            paint.setColor(wtb.v0(wtb.Fi, rtbVar));
            this.b = true;
            this.c = rtbVar;
            e();
        }
    }

    @Override // je6
    public final boolean a() {
        return this.Q;
    }

    public final void b(String str, View.OnClickListener onClickListener, boolean z) {
        if (!this.H && z) {
            z = true;
        }
        this.H = true;
        rp8 rp8Var = this.f;
        if (z && rp8Var.c.h()) {
            rp8Var.a();
        }
        rp8Var.c(str, z, true);
        sp8 sp8Var = this.w;
        sp8Var.setContentDescription(str);
        if (this.L) {
            return;
        }
        sp8Var.setOnClickListener(onClickListener);
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.r = true;
        this.F = z;
        rp8 rp8Var = this.h;
        rp8Var.c(charSequence, z2, true);
        rp8Var.setContentDescription(charSequence);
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
        ofFloat.addUpdateListener(new ze0(this, (byte) 10));
        this.x.addListener(new jb8(this, (byte) 18));
        this.x.setDuration(250L);
        this.x.setInterpolator(j63.f);
        this.x.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M;
        b03 b03Var = this.J;
        rp8 rp8Var = this.h;
        if (b03Var != null) {
            a03 a03Var = b03Var.a;
            if (a03Var.h == 0) {
                M = 0;
            } else {
                M = ol.M(11.0f) + a03Var.s;
            }
            float M2 = ((M * 0.85f) + ol.M(3.0f)) / 2.0f;
            tm tmVar = this.M;
            tmVar.e(false, M2);
            float e = (rp8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + ol.M(3.0f);
            tm tmVar2 = this.N;
            tmVar2.e(false, e);
            rp8Var.setTranslationX(-tmVar.c);
            this.J.setTranslationX(tmVar2.c - tmVar.c);
        } else if (rp8Var != null) {
            rp8Var.setTranslationX(0.0f);
        }
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        float f = this.s;
        rtb rtbVar = this.c;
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
                gq8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                float f5 = i;
                canvas.drawRoundRect(rectF, f5, f5, gq8.d().e());
            } else {
                if (z) {
                    paint.setColor(wtb.v0(wtb.Fi, rtbVar));
                }
                paint.setAlpha(ds7.d4);
                float f6 = i;
                canvas.drawRoundRect(rectF, f6, f6, paint);
            }
            invalidate();
        }
        boolean z3 = d21.a;
        if (!this.I) {
            int measuredWidth = getMeasuredWidth();
            gf1 gf1Var = this.E;
            gf1Var.f = measuredWidth;
            gf1Var.a(i, canvas, rectF, null);
        }
        if (this.s != 0.0f && this.F) {
            if (z) {
                paint.setColor(wtb.v0(wtb.Fi, rtbVar));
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
        rp8 rp8Var = this.h;
        rp8Var.setAlpha(f);
        rp8Var.setTranslationY((1.0f - this.s) * ol.M(12.0f));
        float f2 = 1.0f - this.s;
        sp8 sp8Var = this.w;
        sp8Var.setAlpha(f2);
        sp8Var.setTranslationY((-ol.M(12.0f)) * this.s);
        sp8Var.setVisibility(this.s == 1.0f ? 4 : 0);
        rp8Var.setVisibility(this.s == 0.0f ? 4 : 0);
        invalidate();
    }

    public n79 getIconView() {
        return this.G;
    }

    public un getTextView() {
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
        n79 n79Var = this.G;
        n79Var.f(i, 24, 24, null);
        gf1 gf1Var = this.E;
        gf1Var.g = 2.0f;
        gf1Var.p = new qj8(this, (byte) 4);
        invalidate();
        n79Var.setVisibility(0);
    }

    @Override // je6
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
            ofFloat.addUpdateListener(new lt7(this, (byte) 15));
            this.R.addListener(new zh4((byte) 24, this, z));
            this.R.setDuration(320L);
            this.R.setInterpolator(j63.h);
            this.R.start();
        }
    }

    public tp8(rtb rtbVar, Context context, boolean z) {
        this(ol.M(8.0f), rtbVar, context, z);
    }
}
