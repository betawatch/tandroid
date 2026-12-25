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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class r09 extends FrameLayout implements pn6 {
    public ValueAnimator H;
    Path I;
    public final hh1 J;
    public boolean K;
    public final yi9 L;
    public boolean M;
    public boolean N;
    public a33 O;
    public boolean P;
    public boolean Q;
    public final io R;
    public final io S;
    public rm2 T;
    public float U;
    public boolean V;
    public ValueAnimator W;
    public final Paint a;
    public final boolean b;
    public final z6c c;
    public float d;
    public boolean e;
    public long f;
    public final o09 h;
    public final p09 n;
    public final p09 r;
    public final int s;
    public boolean w;
    public float x;
    public final q09 y;

    public r09(int i, z6c z6cVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.h = new o09(this, (byte) 0);
        this.I = new Path();
        this.P = true;
        this.R = new io(this);
        this.S = new io(this);
        this.U = 0.0f;
        this.s = i;
        hh1 hh1Var = new hh1();
        this.J = hh1Var;
        hh1Var.n = 1.2f;
        hh1Var.k = false;
        hh1Var.m = 4.0f;
        LinearLayout j = hd9.j(context, 0);
        p09 p09Var = new p09(this, context, (byte) 0);
        this.n = p09Var;
        p09Var.b(0.35f, 350L, k93.h);
        p09Var.setGravity(17);
        p09Var.setTextColor(-1);
        p09Var.setTextSize(cn.M(14.0f));
        p09Var.setTypeface(cn.o());
        yi9 yi9Var = new yi9(context);
        this.L = yi9Var;
        yi9Var.setColorFilter(-1);
        yi9Var.setVisibility(8);
        q09 q09Var = new q09(this, context);
        this.y = q09Var;
        q09Var.addView(j, eff.e(-2, -2, 17));
        int p = mr2.p(-1, v28.E1);
        q09Var.setBackground(d7c.h0(i, i, i, i, 0, p, p));
        j.addView(p09Var, eff.r(-2, -2, 16));
        j.addView(yi9Var, eff.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(q09Var);
        setOutlineProvider(s3d.b);
        byte b = 1;
        setClipToOutline(true);
        slf.b(this, 0.02f, 1.2f);
        if (z) {
            p09 p09Var2 = new p09(this, context, b);
            this.r = p09Var2;
            p09Var2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
            p09Var2.setGravity(17);
            f8c.U(p09Var2, d7c.Bi, z6cVar);
            p09Var2.setTextSize(cn.M(14.0f));
            p09Var2.setTypeface(cn.o());
            p09Var2.getDrawable().K = true;
            int M = cn.M(8.0f);
            int p2 = mr2.p(-1, v28.E1);
            p09Var2.setBackground(d7c.h0(M, M, M, M, 0, p2, p2));
            addView(p09Var2);
            paint.setColor(d7c.u0(d7c.xi, z6cVar));
            this.b = true;
            this.c = z6cVar;
            e();
        }
    }

    @Override // pn6
    public final boolean a() {
        return this.V;
    }

    public final void b(String str, View.OnClickListener onClickListener, boolean z) {
        if (!this.M && z) {
            z = true;
        }
        this.M = true;
        p09 p09Var = this.n;
        if (z && p09Var.c.h()) {
            p09Var.a();
        }
        p09Var.c(str, z, true);
        q09 q09Var = this.y;
        q09Var.setContentDescription(str);
        if (this.Q) {
            return;
        }
        q09Var.setOnClickListener(onClickListener);
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.w = true;
        this.K = z;
        p09 p09Var = this.r;
        p09Var.c(charSequence, z2, true);
        p09Var.setContentDescription(charSequence);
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
        ofFloat.addUpdateListener(new xg0(this, (byte) 9));
        this.H.addListener(new a58(this, (byte) 27));
        this.H.setDuration(250L);
        this.H.setInterpolator(k93.f);
        this.H.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        long j;
        long min;
        a33 a33Var = this.O;
        p09 p09Var = this.r;
        if (a33Var != null) {
            io ioVar = this.R;
            ioVar.f(false, (((a33Var.a.g == 0 ? 0 : cn.M(11.0f) + r2.r) * 0.85f) + cn.M(3.0f)) / 2.0f);
            float e = (p09Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + cn.M(3.0f);
            io ioVar2 = this.S;
            ioVar2.f(false, e);
            p09Var.setTranslationX(-ioVar.c);
            this.O.setTranslationX(ioVar2.c - ioVar.c);
        } else if (p09Var != null) {
            p09Var.setTranslationX(0.0f);
        }
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        boolean z = e41.a;
        boolean z2 = this.N;
        float f2 = this.x;
        boolean z3 = !(f2 == 1.0f && this.K) && (this.P || !z2);
        z6c z6cVar = this.c;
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
            e19.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            float f7 = i;
            canvas.drawRoundRect(rectF, f7, f7, e19.d().e());
            paint = paint;
        } else {
            f = 1.0f;
            j = 0;
            if (z4) {
                paint = paint;
                paint.setColor(d7c.u0(d7c.xi, z6cVar));
            } else {
                paint = paint;
            }
            paint.setAlpha(v28.d4);
            float f8 = i;
            canvas.drawRoundRect(rectF, f8, f8, paint);
        }
        hh1 hh1Var = this.J;
        if (!z2) {
            hh1Var.f = getMeasuredWidth();
            hh1Var.a(i, canvas, rectF, null);
        }
        if (z3) {
            xl2.e().c((z2 || hh1Var.g >= f) ? 15 : 30, this.h);
        } else {
            this.f = j;
        }
        if (this.x != 0.0f && this.K) {
            if (z4) {
                paint.setColor(d7c.u0(d7c.xi, z6cVar));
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
        p09 p09Var = this.r;
        p09Var.setAlpha(f);
        p09Var.setTranslationY((1.0f - this.x) * cn.M(12.0f));
        float f2 = 1.0f - this.x;
        q09 q09Var = this.y;
        q09Var.setAlpha(f2);
        q09Var.setTranslationY((-cn.M(12.0f)) * this.x);
        q09Var.setVisibility(this.x == 1.0f ? 4 : 0);
        p09Var.setVisibility(this.x == 0.0f ? 4 : 0);
        invalidate();
    }

    public yi9 getIconView() {
        return this.L;
    }

    public kp getTextView() {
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
        yi9 yi9Var = this.L;
        yi9Var.f(i, 24, 24, null);
        vi9 animatedDrawable = yi9Var.getAnimatedDrawable();
        animatedDrawable.f0 = animatedDrawable.e[1] >= 60;
        hh1 hh1Var = this.J;
        hh1Var.g = 2.0f;
        hh1Var.p = new o09(this, (byte) 1);
        invalidate();
        yi9Var.setVisibility(0);
    }

    @Override // pn6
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
            ofFloat.addUpdateListener(new qg6(this, (byte) 25));
            this.W.addListener(new wp4((byte) 23, this, z));
            this.W.setDuration(320L);
            this.W.setInterpolator(k93.h);
            this.W.start();
        }
    }

    public r09(z6c z6cVar, Context context, boolean z) {
        this(cn.M(8.0f), z6cVar, context, z);
    }
}
