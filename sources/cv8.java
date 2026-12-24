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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class cv8 extends FrameLayout implements rh6 {
    public ValueAnimator E;
    Path F;
    public final qf1 G;
    public boolean H;
    public final fd9 I;
    public boolean J;
    public boolean K;
    public s03 L;
    public boolean M;
    public boolean N;
    public final gn O;
    public final gn P;
    public nk2 Q;
    public float R;
    public boolean S;
    public ValueAnimator T;
    public final Paint a;
    public final boolean b;
    public final k0c c;
    public float d;
    public boolean e;
    public long f;
    public final zu8 h;
    public final av8 n;
    public final av8 r;
    public final int s;
    public boolean w;
    public float x;
    public final bv8 y;

    public cv8(int i, k0c k0cVar, Context context, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.h = new zu8(this, (byte) 0);
        this.F = new Path();
        this.M = true;
        this.O = new gn(this);
        this.P = new gn(this);
        this.R = 0.0f;
        this.s = i;
        qf1 qf1Var = new qf1();
        this.G = qf1Var;
        qf1Var.n = 1.2f;
        qf1Var.k = false;
        qf1Var.m = 4.0f;
        LinearLayout i2 = nu9.i(context, 0);
        av8 av8Var = new av8(this, context, (byte) 0);
        this.n = av8Var;
        av8Var.b(0.35f, 350L, a73.h);
        av8Var.setGravity(17);
        av8Var.setTextColor(-1);
        av8Var.setTextSize(bm.M(14.0f));
        av8Var.setTypeface(bm.o());
        fd9 fd9Var = new fd9(context);
        this.I = fd9Var;
        fd9Var.setColorFilter(-1);
        fd9Var.setVisibility(8);
        bv8 bv8Var = new bv8(this, context);
        this.y = bv8Var;
        bv8Var.addView(i2, n6f.e(-2, -2, 17));
        int p = fp2.p(-1, xw7.E1);
        bv8Var.setBackground(p0c.h0(i, i, i, i, 0, p, p));
        i2.addView(av8Var, n6f.r(-2, -2, 16));
        i2.addView(fd9Var, n6f.q(24, 24, 0.0f, 16, 4, 0, 0, 0));
        addView(bv8Var);
        setOutlineProvider(svc.b);
        byte b = 1;
        setClipToOutline(true);
        bdf.b(this, 0.02f, 1.2f);
        if (z) {
            av8 av8Var2 = new av8(this, context, b);
            this.r = av8Var2;
            av8Var2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
            av8Var2.setGravity(17);
            r1c.U(av8Var2, p0c.Bi, k0cVar);
            av8Var2.setTextSize(bm.M(14.0f));
            av8Var2.setTypeface(bm.o());
            av8Var2.getDrawable().K = true;
            int M = bm.M(8.0f);
            int p2 = fp2.p(-1, xw7.E1);
            av8Var2.setBackground(p0c.h0(M, M, M, M, 0, p2, p2));
            addView(av8Var2);
            paint.setColor(p0c.u0(p0c.xi, k0cVar));
            this.b = true;
            this.c = k0cVar;
            e();
        }
    }

    @Override // rh6
    public final boolean a() {
        return this.S;
    }

    public final void b(String str, View.OnClickListener onClickListener, boolean z) {
        if (!this.J && z) {
            z = true;
        }
        this.J = true;
        av8 av8Var = this.n;
        if (z && av8Var.c.h()) {
            av8Var.a();
        }
        av8Var.c(str, z, true);
        bv8 bv8Var = this.y;
        bv8Var.setContentDescription(str);
        if (this.N) {
            return;
        }
        bv8Var.setOnClickListener(onClickListener);
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        this.w = true;
        this.H = z;
        av8 av8Var = this.r;
        av8Var.c(charSequence, z2, true);
        av8Var.setContentDescription(charSequence);
        d(z2);
    }

    public final void d(boolean z) {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.E.cancel();
        }
        if (!z) {
            this.x = this.w ? 1.0f : 0.0f;
            e();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, this.w ? 1.0f : 0.0f);
        this.E = ofFloat;
        ofFloat.addUpdateListener(new lf0(this, (byte) 9));
        this.E.addListener(new t58(this, (byte) 25));
        this.E.setDuration(250L);
        this.E.setInterpolator(a73.f);
        this.E.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        long j;
        long min;
        s03 s03Var = this.L;
        av8 av8Var = this.r;
        if (s03Var != null) {
            gn gnVar = this.O;
            gnVar.f(false, (((s03Var.a.g == 0 ? 0 : bm.M(11.0f) + r2.r) * 0.85f) + bm.M(3.0f)) / 2.0f);
            float e = (av8Var.getDrawable().e() / 2.0f) + (getMeasuredWidth() / 2.0f) + bm.M(3.0f);
            gn gnVar2 = this.P;
            gnVar2.f(false, e);
            av8Var.setTranslationX(-gnVar.c);
            this.L.setTranslationX(gnVar2.c - gnVar.c);
        } else if (av8Var != null) {
            av8Var.setTranslationX(0.0f);
        }
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        boolean z = l21.a;
        boolean z2 = this.K;
        float f2 = this.x;
        boolean z3 = !(f2 == 1.0f && this.H) && (this.M || !z2);
        k0c k0cVar = this.c;
        boolean z4 = this.b;
        int i = this.s;
        Paint paint = this.a;
        if (f2 == 1.0f && this.H) {
            f = 1.0f;
            j = 0;
        } else if (this.M) {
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
            pv8.d().f((-getMeasuredWidth()) * 0.1f * this.d, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            float f7 = i;
            canvas.drawRoundRect(rectF, f7, f7, pv8.d().e());
            paint = paint;
        } else {
            f = 1.0f;
            j = 0;
            if (z4) {
                paint = paint;
                paint.setColor(p0c.u0(p0c.xi, k0cVar));
            } else {
                paint = paint;
            }
            paint.setAlpha(xw7.d4);
            float f8 = i;
            canvas.drawRoundRect(rectF, f8, f8, paint);
        }
        qf1 qf1Var = this.G;
        if (!z2) {
            qf1Var.f = getMeasuredWidth();
            qf1Var.a(i, canvas, rectF, null);
        }
        if (z3) {
            tj2.e().c((z2 || qf1Var.g >= f) ? 15 : 30, this.h);
        } else {
            this.f = j;
        }
        if (this.x != 0.0f && this.H) {
            if (z4) {
                paint.setColor(p0c.u0(p0c.xi, k0cVar));
            }
            paint.setAlpha((int) (this.x * 255.0f));
            if (this.x != f) {
                this.F.rewind();
                this.F.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, Math.max(getMeasuredWidth(), getMeasuredHeight()) * 1.4f * this.x, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.F);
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
        av8 av8Var = this.r;
        av8Var.setAlpha(f);
        av8Var.setTranslationY((1.0f - this.x) * bm.M(12.0f));
        float f2 = 1.0f - this.x;
        bv8 bv8Var = this.y;
        bv8Var.setAlpha(f2);
        bv8Var.setTranslationY((-bm.M(12.0f)) * this.x);
        bv8Var.setVisibility(this.x == 1.0f ? 4 : 0);
        av8Var.setVisibility(this.x == 0.0f ? 4 : 0);
        invalidate();
    }

    public fd9 getIconView() {
        return this.I;
    }

    public jo getTextView() {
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
        this.K = z;
        invalidate();
    }

    public void setIcon(int i) {
        fd9 fd9Var = this.I;
        fd9Var.f(i, 24, 24, null);
        cd9 animatedDrawable = fd9Var.getAnimatedDrawable();
        animatedDrawable.c0 = animatedDrawable.e[1] >= 60;
        qf1 qf1Var = this.G;
        qf1Var.g = 2.0f;
        qf1Var.p = new zu8(this, (byte) 1);
        invalidate();
        fd9Var.setVisibility(0);
    }

    @Override // rh6
    public void setLoading(boolean z) {
        if (this.S != z) {
            ValueAnimator valueAnimator = this.T;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.T = null;
            }
            float f = this.R;
            this.S = z;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.T = ofFloat;
            ofFloat.addUpdateListener(new hg6(this, (byte) 22));
            this.T.addListener(new xk4((byte) 23, this, z));
            this.T.setDuration(320L);
            this.T.setInterpolator(a73.h);
            this.T.start();
        }
    }

    public cv8(k0c k0cVar, Context context, boolean z) {
        this(bm.M(8.0f), k0cVar, context, z);
    }
}
