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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class uu8 extends FrameLayout implements jh6 {
    public ValueAnimator H;
    Path I;
    public final vf1 J;
    public boolean K;
    public final lc9 L;
    public boolean M;
    public boolean N;
    public b03 O;
    public boolean P;
    public boolean Q;
    public final sn R;
    public final sn S;
    public yj2 T;
    public float U;
    public boolean V;
    public ValueAnimator W;
    public final Paint a;
    public final boolean b;
    public final ule c;
    public float d;
    public boolean e;
    public long f;
    public final ru8 h;
    public final su8 n;
    public final su8 r;
    public final int s;
    public boolean w;
    public float x;
    public final tu8 y;

    public uu8(int i, ule uleVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.h = new ru8(this, (byte) 0);
        this.I = new Path();
        this.P = true;
        this.R = new sn(this);
        this.S = new sn(this);
        this.U = 0.0f;
        this.s = i;
        vf1 vf1Var = new vf1();
        this.J = vf1Var;
        vf1Var.n = 1.2f;
        vf1Var.k = false;
        vf1Var.m = 4.0f;
        LinearLayout j = y69.j(context, 0);
        su8 su8Var = new su8(this, context, (byte) 0);
        this.n = su8Var;
        su8Var.b(0.35f, 350L, i63.h);
        su8Var.setGravity(17);
        su8Var.setTextColor(-1);
        su8Var.setTextSize(nm.M(14.0f));
        su8Var.setTypeface(nm.o());
        lc9 lc9Var = new lc9(context);
        this.L = lc9Var;
        lc9Var.setColorFilter(-1);
        lc9Var.setVisibility(8);
        tu8 tu8Var = new tu8(this, context);
        this.y = tu8Var;
        tu8Var.addView(j, euh.e(-2, -2, 17));
        int p = so2.p(-1, ex7.E1);
        tu8Var.setBackground(yle.h0(i, i, i, i, 0, p, p));
        j.addView(su8Var, euh.r(-2, -2, 16));
        j.addView(lc9Var, euh.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(tu8Var);
        setOutlineProvider(uif.b);
        byte b = 1;
        setClipToOutline(true);
        u0i.b(this, 0.02f, 1.2f);
        if (z) {
            su8 su8Var2 = new su8(this, context, b);
            this.r = su8Var2;
            su8Var2.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
            su8Var2.setGravity(17);
            ane.U(su8Var2, yle.Bi, uleVar);
            su8Var2.setTextSize(nm.M(14.0f));
            su8Var2.setTypeface(nm.o());
            su8Var2.getDrawable().K = true;
            int M = nm.M(8.0f);
            int p2 = so2.p(-1, ex7.E1);
            su8Var2.setBackground(yle.h0(M, M, M, M, 0, p2, p2));
            addView(su8Var2);
            paint.setColor(yle.u0(yle.xi, uleVar));
            this.b = true;
            this.c = uleVar;
            e();
        }
    }

    @Override // jh6
    public final boolean a() {
        return this.V;
    }

    public final void b(String str, View.OnClickListener onClickListener, boolean z) {
        if (!this.M && z) {
            z = true;
        }
        this.M = true;
        su8 su8Var = this.n;
        if (z && su8Var.c.h()) {
            su8Var.a();
        }
        su8Var.c(str, z, true);
        tu8 tu8Var = this.y;
        tu8Var.setContentDescription(str);
        if (this.Q) {
            return;
        }
        tu8Var.setOnClickListener(onClickListener);
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.w = true;
        this.K = z;
        su8 su8Var = this.r;
        su8Var.c(charSequence, z2, true);
        su8Var.setContentDescription(charSequence);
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
        ofFloat.addUpdateListener(new bg0(this, (byte) 9));
        this.H.addListener(new my7(this, (byte) 28));
        this.H.setDuration(250L);
        this.H.setInterpolator(i63.f);
        this.H.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        long j;
        long min;
        b03 b03Var = this.O;
        su8 su8Var = this.r;
        if (b03Var != null) {
            sn snVar = this.R;
            snVar.f(false, (((b03Var.a.g == 0 ? 0 : nm.M(11.0f) + r2.r) * 0.85f) + nm.M(3.0f)) / 2.0f);
            float e = (su8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + nm.M(3.0f);
            sn snVar2 = this.S;
            snVar2.f(false, e);
            su8Var.setTranslationX(-snVar.c);
            this.O.setTranslationX(snVar2.c - snVar.c);
        } else if (su8Var != null) {
            su8Var.setTranslationX(0.0f);
        }
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        boolean z = z21.a;
        boolean z2 = this.N;
        float f2 = this.x;
        boolean z3 = !(f2 == 1.0f && this.K) && (this.P || !z2);
        ule uleVar = this.c;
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
            hv8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            float f7 = i;
            canvas.drawRoundRect(rectF, f7, f7, hv8.d().e());
            paint = paint;
        } else {
            f = 1.0f;
            j = 0;
            if (z4) {
                paint = paint;
                paint.setColor(yle.u0(yle.xi, uleVar));
            } else {
                paint = paint;
            }
            paint.setAlpha(ex7.d4);
            float f8 = i;
            canvas.drawRoundRect(rectF, f8, f8, paint);
        }
        vf1 vf1Var = this.J;
        if (!z2) {
            vf1Var.f = getMeasuredWidth();
            vf1Var.a(i, canvas, rectF, null);
        }
        if (z3) {
            ej2.e().c((z2 || vf1Var.g >= f) ? 15 : 30, this.h);
        } else {
            this.f = j;
        }
        if (this.x != 0.0f && this.K) {
            if (z4) {
                paint.setColor(yle.u0(yle.xi, uleVar));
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
        su8 su8Var = this.r;
        su8Var.setAlpha(f);
        su8Var.setTranslationY((1.0f - this.x) * nm.M(12.0f));
        float f2 = 1.0f - this.x;
        tu8 tu8Var = this.y;
        tu8Var.setAlpha(f2);
        tu8Var.setTranslationY((-nm.M(12.0f)) * this.x);
        tu8Var.setVisibility(this.x == 1.0f ? 4 : 0);
        su8Var.setVisibility(this.x == 0.0f ? 4 : 0);
        invalidate();
    }

    public lc9 getIconView() {
        return this.L;
    }

    public vo getTextView() {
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
        lc9 lc9Var = this.L;
        lc9Var.f(i, 24, 24, null);
        ic9 animatedDrawable = lc9Var.getAnimatedDrawable();
        animatedDrawable.f0 = animatedDrawable.e[1] >= 60;
        vf1 vf1Var = this.J;
        vf1Var.g = 2.0f;
        vf1Var.p = new ru8(this, (byte) 1);
        invalidate();
        lc9Var.setVisibility(0);
    }

    @Override // jh6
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
            ofFloat.addUpdateListener(new na6(this, (byte) 25));
            this.W.addListener(new wl4(this, z, (byte) 23));
            this.W.setDuration(320L);
            this.W.setInterpolator(i63.h);
            this.W.start();
        }
    }

    public uu8(ule uleVar, Context context, boolean z) {
        this(nm.M(8.0f), uleVar, context, z);
    }
}
