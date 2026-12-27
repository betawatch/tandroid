// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class n09 extends FrameLayout implements jn6 {
    public ValueAnimator H;
    Path I;
    public final ch1 J;
    public boolean K;
    public final ti9 L;
    public boolean M;
    public boolean N;
    public t23 O;
    public boolean P;
    public boolean Q;
    public final go R;
    public final go S;
    public km2 T;
    public float U;
    public boolean V;
    public ValueAnimator W;
    public final Paint a;
    public final boolean b;
    public final bqd c;
    public float d;
    public boolean e;
    public long f;
    public final k09 h;
    public final l09 n;
    public final l09 r;
    public final int s;
    public boolean w;
    public float x;
    public final m09 y;

    public n09(int i, bqd bqdVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.h = new k09(this, (byte) 0);
        this.I = new Path();
        this.P = true;
        this.R = new go(this);
        this.S = new go(this);
        this.U = 0.0f;
        this.s = i;
        ch1 ch1Var = new ch1();
        this.J = ch1Var;
        ch1Var.n = 1.2f;
        ch1Var.k = false;
        ch1Var.m = 4.0f;
        LinearLayout j = dd9.j(context, 0);
        l09 l09Var = new l09(this, context, (byte) 0);
        this.n = l09Var;
        l09Var.b(0.35f, 350L, c93.h);
        l09Var.setGravity(17);
        l09Var.setTextColor(-1);
        l09Var.setTextSize(an.M(14.0f));
        l09Var.setTypeface(an.o());
        ti9 ti9Var = new ti9(context);
        this.L = ti9Var;
        ti9Var.setColorFilter(-1);
        ti9Var.setVisibility(8);
        m09 m09Var = new m09(this, context);
        this.y = m09Var;
        m09Var.addView(j, hyg.e(-2, -2, 17));
        int p = fr2.p(-1, q28.E1);
        m09Var.setBackground(fqd.h0(i, i, i, i, 0, p, p));
        j.addView(l09Var, hyg.r(-2, -2, 16));
        j.addView(ti9Var, hyg.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(m09Var);
        setOutlineProvider(ume.b);
        byte b = 1;
        setClipToOutline(true);
        y4h.b(this, 0.02f, 1.2f);
        if (z) {
            l09 l09Var2 = new l09(this, context, b);
            this.r = l09Var2;
            l09Var2.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
            l09Var2.setGravity(17);
            hrd.U(l09Var2, fqd.Bi, bqdVar);
            l09Var2.setTextSize(an.M(14.0f));
            l09Var2.setTypeface(an.o());
            l09Var2.getDrawable().K = true;
            int M = an.M(8.0f);
            int p2 = fr2.p(-1, q28.E1);
            l09Var2.setBackground(fqd.h0(M, M, M, M, 0, p2, p2));
            addView(l09Var2);
            paint.setColor(fqd.u0(fqd.xi, bqdVar));
            this.b = true;
            this.c = bqdVar;
            e();
        }
    }

    @Override // jn6
    public final boolean a() {
        return this.V;
    }

    public final void b(String str, View.OnClickListener onClickListener, boolean z) {
        if (!this.M && z) {
            z = true;
        }
        this.M = true;
        l09 l09Var = this.n;
        if (z && l09Var.c.h()) {
            l09Var.a();
        }
        l09Var.c(str, z, true);
        m09 m09Var = this.y;
        m09Var.setContentDescription(str);
        if (this.Q) {
            return;
        }
        m09Var.setOnClickListener(onClickListener);
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.w = true;
        this.K = z;
        l09 l09Var = this.r;
        l09Var.c(charSequence, z2, true);
        l09Var.setContentDescription(charSequence);
        d(z2);
    }

    public final void d(boolean z) {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.H.cancel();
        }
        if (!z) {
            this.x = this.w ? 1.0f : 0.0f;
            e();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, this.w ? 1.0f : 0.0f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new ug0(this, (byte) 9));
        this.H.addListener(new v48(this, (byte) 27));
        this.H.setDuration(250L);
        this.H.setInterpolator(c93.f);
        this.H.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        long j;
        long min;
        t23 t23Var = this.O;
        l09 l09Var = this.r;
        if (t23Var != null) {
            go goVar = this.R;
            goVar.f(false, (((t23Var.a.g == 0 ? 0 : an.M(11.0f) + r2.r) * 0.85f) + an.M(3.0f)) / 2.0f);
            float e = (l09Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + an.M(3.0f);
            go goVar2 = this.S;
            goVar2.f(false, e);
            l09Var.setTranslationX(-goVar.c);
            this.O.setTranslationX(goVar2.c - goVar.c);
        } else if (l09Var != null) {
            l09Var.setTranslationX(0.0f);
        }
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        boolean z = z31.a;
        boolean z2 = this.N;
        float f2 = this.x;
        boolean z3 = !(f2 == 1.0f && this.K) && (this.P || !z2);
        bqd bqdVar = this.c;
        boolean z4 = this.b;
        int i = this.s;
        Paint paint = this.a;
        if (f2 == 1.0f && this.K) {
            f = 1.0f;
            j = 0;
        } else if (this.P) {
            j = 0;
            long uptimeMillis = SystemClock.uptimeMillis();
            long j2 = this.f;
            if (j2 == 0) {
                f = 1.0f;
                min = 0;
            } else {
                f = 1.0f;
                min = Math.min(uptimeMillis - j2, 100L);
            }
            this.f = uptimeMillis;
            float f3 = (min * 0.96f) / 1000.0f;
            boolean z5 = this.e;
            float f4 = this.d;
            if (z5) {
                float f5 = f4 + f3;
                this.d = f5;
                if (f5 > 3.0f) {
                    this.e = false;
                }
            } else {
                float f6 = f4 - f3;
                this.d = f6;
                if (f6 < f) {
                    this.e = true;
                }
            }
            a19.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            float f7 = i;
            canvas.drawRoundRect(rectF, f7, f7, a19.d().e());
            paint = paint;
        } else {
            f = 1.0f;
            j = 0;
            if (z4) {
                paint = paint;
                paint.setColor(fqd.u0(fqd.xi, bqdVar));
            } else {
                paint = paint;
            }
            paint.setAlpha(q28.d4);
            float f8 = i;
            canvas.drawRoundRect(rectF, f8, f8, paint);
        }
        ch1 ch1Var = this.J;
        if (!z2) {
            ch1Var.f = getMeasuredWidth();
            ch1Var.a(i, canvas, rectF, null);
        }
        if (z3) {
            pl2.e().c((z2 || ch1Var.g >= f) ? 15 : 30, this.h);
        } else {
            this.f = j;
        }
        if (this.x != 0.0f && this.K) {
            if (z4) {
                paint.setColor(fqd.u0(fqd.xi, bqdVar));
            }
            paint.setAlpha((int) (this.x * 255.0f));
            if (this.x != f) {
                this.I.rewind();
                this.I.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, Math.max(getMeasuredWidth(), getMeasuredHeight()) * 1.4f * this.x, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.I);
                float f9 = i;
                canvas.drawRoundRect(rectF, f9, f9, paint);
                canvas.restore();
            } else {
                float f10 = i;
                canvas.drawRoundRect(rectF, f10, f10, paint);
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        float f = this.x;
        l09 l09Var = this.r;
        l09Var.setAlpha(f);
        l09Var.setTranslationY((1.0f - this.x) * an.M(12.0f));
        float f2 = 1.0f - this.x;
        m09 m09Var = this.y;
        m09Var.setAlpha(f2);
        m09Var.setTranslationY((-an.M(12.0f)) * this.x);
        m09Var.setVisibility(this.x == 1.0f ? 4 : 0);
        l09Var.setVisibility(this.x == 0.0f ? 4 : 0);
        invalidate();
    }

    public ti9 getIconView() {
        return this.L;
    }

    public ip getTextView() {
        return this.n;
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.y.isEnabled();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.y.setEnabled(z);
    }

    public void setFlickerDisabled(boolean z) {
        this.N = z;
        invalidate();
    }

    public void setIcon(int i) {
        ti9 ti9Var = this.L;
        ti9Var.f(i, 24, 24, null);
        qi9 animatedDrawable = ti9Var.getAnimatedDrawable();
        animatedDrawable.f0 = animatedDrawable.e[1] >= 60;
        ch1 ch1Var = this.J;
        ch1Var.g = 2.0f;
        ch1Var.p = new k09(this, (byte) 1);
        invalidate();
        ti9Var.setVisibility(0);
    }

    @Override // jn6
    public void setLoading(boolean z) {
        if (this.V != z) {
            ValueAnimator valueAnimator = this.W;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.W = null;
            }
            float f = this.U;
            this.V = z;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.W = ofFloat;
            ofFloat.addUpdateListener(new jg6(this, (byte) 25));
            this.W.addListener(new op4((byte) 23, this, z));
            this.W.setDuration(320L);
            this.W.setInterpolator(c93.h);
            this.W.start();
        }
    }

    public n09(bqd bqdVar, Context context, boolean z) {
        this(an.M(8.0f), bqdVar, context, z);
    }
}
