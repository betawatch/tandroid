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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class q19 extends FrameLayout implements sn6 {
    public ValueAnimator H;
    Path I;
    public final jh1 J;
    public boolean K;
    public final yj9 L;
    public boolean M;
    public boolean N;
    public c33 O;
    public boolean P;
    public boolean Q;
    public final io R;
    public final io S;
    public tm2 T;
    public float U;
    public boolean V;
    public ValueAnimator W;
    public final Paint a;
    public final boolean b;
    public final h8c c;
    public float d;
    public boolean e;
    public long f;
    public final n19 h;
    public final o19 n;
    public final o19 r;
    public final int s;
    public boolean w;
    public float x;
    public final p19 y;

    public q19(int i, h8c h8cVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.h = new n19(this, (byte) 0);
        this.I = new Path();
        this.P = true;
        this.R = new io(this);
        this.S = new io(this);
        this.U = 0.0f;
        this.s = i;
        jh1 jh1Var = new jh1();
        this.J = jh1Var;
        jh1Var.n = 1.2f;
        jh1Var.k = false;
        jh1Var.m = 4.0f;
        LinearLayout j = dg9.j(context, 0);
        o19 o19Var = new o19(this, context, (byte) 0);
        this.n = o19Var;
        o19Var.b(0.35f, 350L, m93.h);
        o19Var.setGravity(17);
        o19Var.setTextColor(-1);
        o19Var.setTextSize(cn.M(14.0f));
        o19Var.setTypeface(cn.o());
        yj9 yj9Var = new yj9(context);
        this.L = yj9Var;
        yj9Var.setColorFilter(-1);
        yj9Var.setVisibility(8);
        p19 p19Var = new p19(this, context);
        this.y = p19Var;
        p19Var.addView(j, mgf.e(-2, -2, 17));
        int p = or2.p(-1, j38.E1);
        p19Var.setBackground(l8c.h0(i, i, i, i, 0, p, p));
        j.addView(o19Var, mgf.r(-2, -2, 16));
        j.addView(yj9Var, mgf.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(p19Var);
        setOutlineProvider(d5d.b);
        byte b = 1;
        setClipToOutline(true);
        anf.b(this, 0.02f, 1.2f);
        if (z) {
            o19 o19Var2 = new o19(this, context, b);
            this.r = o19Var2;
            o19Var2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
            o19Var2.setGravity(17);
            n9c.U(o19Var2, l8c.Bi, h8cVar);
            o19Var2.setTextSize(cn.M(14.0f));
            o19Var2.setTypeface(cn.o());
            o19Var2.getDrawable().K = true;
            int M = cn.M(8.0f);
            int p2 = or2.p(-1, j38.E1);
            o19Var2.setBackground(l8c.h0(M, M, M, M, 0, p2, p2));
            addView(o19Var2);
            paint.setColor(l8c.u0(l8c.xi, h8cVar));
            this.b = true;
            this.c = h8cVar;
            e();
        }
    }

    @Override // sn6
    public final boolean a() {
        return this.V;
    }

    public final void b(String str, View.OnClickListener onClickListener, boolean z) {
        if (!this.M && z) {
            z = true;
        }
        this.M = true;
        o19 o19Var = this.n;
        if (z && o19Var.c.h()) {
            o19Var.a();
        }
        o19Var.c(str, z, true);
        p19 p19Var = this.y;
        p19Var.setContentDescription(str);
        if (this.Q) {
            return;
        }
        p19Var.setOnClickListener(onClickListener);
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.w = true;
        this.K = z;
        o19 o19Var = this.r;
        o19Var.c(charSequence, z2, true);
        o19Var.setContentDescription(charSequence);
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
        this.H.addListener(new o58(this, (byte) 27));
        this.H.setDuration(250L);
        this.H.setInterpolator(m93.f);
        this.H.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        long j;
        long min;
        c33 c33Var = this.O;
        o19 o19Var = this.r;
        if (c33Var != null) {
            io ioVar = this.R;
            ioVar.f(false, (((c33Var.a.g == 0 ? 0 : cn.M(11.0f) + r2.r) * 0.85f) + cn.M(3.0f)) / 2.0f);
            float e = (o19Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + cn.M(3.0f);
            io ioVar2 = this.S;
            ioVar2.f(false, e);
            o19Var.setTranslationX(-ioVar.c);
            this.O.setTranslationX(ioVar2.c - ioVar.c);
        } else if (o19Var != null) {
            o19Var.setTranslationX(0.0f);
        }
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        boolean z = g41.a;
        boolean z2 = this.N;
        float f2 = this.x;
        boolean z3 = !(f2 == 1.0f && this.K) && (this.P || !z2);
        h8c h8cVar = this.c;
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
            d29.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            float f7 = i;
            canvas.drawRoundRect(rectF, f7, f7, d29.d().e());
            paint = paint;
        } else {
            f = 1.0f;
            j = 0;
            if (z4) {
                paint = paint;
                paint.setColor(l8c.u0(l8c.xi, h8cVar));
            } else {
                paint = paint;
            }
            paint.setAlpha(j38.d4);
            float f8 = i;
            canvas.drawRoundRect(rectF, f8, f8, paint);
        }
        jh1 jh1Var = this.J;
        if (!z2) {
            jh1Var.f = getMeasuredWidth();
            jh1Var.a(i, canvas, rectF, null);
        }
        if (z3) {
            zl2.e().c((z2 || jh1Var.g >= f) ? 15 : 30, this.h);
        } else {
            this.f = j;
        }
        if (this.x != 0.0f && this.K) {
            if (z4) {
                paint.setColor(l8c.u0(l8c.xi, h8cVar));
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
        o19 o19Var = this.r;
        o19Var.setAlpha(f);
        o19Var.setTranslationY((1.0f - this.x) * cn.M(12.0f));
        float f2 = 1.0f - this.x;
        p19 p19Var = this.y;
        p19Var.setAlpha(f2);
        p19Var.setTranslationY((-cn.M(12.0f)) * this.x);
        p19Var.setVisibility(this.x == 1.0f ? 4 : 0);
        o19Var.setVisibility(this.x == 0.0f ? 4 : 0);
        invalidate();
    }

    public yj9 getIconView() {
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
        yj9 yj9Var = this.L;
        yj9Var.f(i, 24, 24, null);
        vj9 animatedDrawable = yj9Var.getAnimatedDrawable();
        animatedDrawable.f0 = animatedDrawable.e[1] >= 60;
        jh1 jh1Var = this.J;
        jh1Var.g = 2.0f;
        jh1Var.p = new n19(this, (byte) 1);
        invalidate();
        yj9Var.setVisibility(0);
    }

    @Override // sn6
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
            ofFloat.addUpdateListener(new bm6(this, (byte) 24));
            this.W.addListener(new yp4((byte) 23, this, z));
            this.W.setDuration(320L);
            this.W.setInterpolator(m93.h);
            this.W.start();
        }
    }

    public q19(h8c h8cVar, Context context, boolean z) {
        this(cn.M(8.0f), h8cVar, context, z);
    }
}
