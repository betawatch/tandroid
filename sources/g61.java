// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class g61 extends FrameLayout implements af6, kvb {
    public int E;
    public boolean F;
    public int G;
    public int H;
    public boolean I;
    public int J;
    public d41 K;
    public float L;
    public ValueAnimator M;
    public boolean N;
    public lf6 O;
    public boolean P;
    public float Q;
    public boolean R;
    public ValueAnimator S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public int W;
    public nvb a;
    public boolean a0;
    public int b;
    public boolean b0;
    public final Paint c;
    public Drawable c0;
    public final zn d;
    public float d0;
    public final zn e;
    public boolean e0;
    public final zn f;
    public ValueAnimator f0;
    public xj2 g0;
    public float h;
    public int h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public int l0;
    public final zm n;
    public final View r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public g61(nvb nvbVar, Context context, boolean z) {
        super(context);
        this.b = 8;
        n63 n63Var = n63.h;
        this.n = new zm(350L, n63Var);
        this.G = -1;
        this.I = true;
        this.J = 0;
        this.L = 0.0f;
        this.Q = 0.0f;
        this.U = 1.0f;
        this.d0 = 1.0f;
        this.e0 = true;
        this.h0 = yt7.d4;
        this.s = z;
        this.a = nvbVar;
        b7f.b(this, 0.02f, 1.2f);
        View view = new View(context);
        this.r = view;
        addView(view, n0f.c(-1.0f, -1));
        if (z) {
            int M = ul.M(8.0f);
            int i = svb.Di;
            int w0 = svb.w0(i, nvbVar);
            this.E = w0;
            ShapeDrawable b0 = svb.b0(M, w0);
            mwb M2 = qwb.M(i);
            setBackground(b0);
            qwb.j(this, b0, M2, null, nvbVar);
        }
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(svb.w0(svb.Hi, nvbVar));
        zn znVar = new zn(true, true, false, false, true);
        this.d = znVar;
        znVar.n(0.3f, 250L, n63Var);
        znVar.setCallback(this);
        znVar.w(ul.M(14.0f));
        if (z) {
            znVar.x(ul.o());
        }
        znVar.b = 1;
        zn znVar2 = new zn(j(), true, false);
        this.e = znVar2;
        znVar2.n(0.3f, 250L, n63Var);
        znVar2.setCallback(this);
        znVar2.w(ul.M(12.0f));
        znVar2.b = 1;
        zn znVar3 = new zn(false, false, true);
        this.f = znVar3;
        znVar3.n(0.3f, 250L, n63Var);
        znVar3.setCallback(this);
        znVar3.w(ul.M(12.0f));
        znVar3.x(ul.o());
        znVar3.t("", true, true);
        znVar3.b = 1;
        setWillNotDraw(false);
        updateColors();
    }

    private int getWrapWidth() {
        return getPaddingRight() + getPaddingLeft() + ((int) (b(this.f.c() + ul.M(15.66f), this.n.e(false, this.h)) + this.d.c() + (this.b0 ? ul.M(12.0f) : 0.0f)));
    }

    private void setRippleColor(int i) {
        View view = this.r;
        Drawable background = view.getBackground();
        if (background == null || this.H != i) {
            this.H = i;
            if (background instanceof RippleDrawable) {
                ((RippleDrawable) background).setColor(ColorStateList.valueOf(i));
            } else {
                int i2 = this.b;
                view.setBackground(svb.Y(i, i2, i2));
            }
        }
    }

    @Override // af6
    public final boolean a() {
        return this.R;
    }

    public float b(float f, float f2) {
        return f * f2;
    }

    public final void c(int i, boolean z) {
        zn znVar = this.f;
        if (z) {
            znVar.a();
            int i2 = this.W;
            if (i != i2 && i > 0 && i2 > 0) {
                ValueAnimator valueAnimator = this.V;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.V = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.V = ofFloat;
                ofFloat.addUpdateListener(new e61(this, (byte) 0));
                this.V.addListener(new f61(this, (byte) 1));
                f10.o(2.0f, this.V);
                this.V.setDuration(200L);
                this.V.start();
            }
        }
        this.W = i;
        this.h = (i != 0 || this.a0) ? 1.0f : 0.0f;
        znVar.t(fg6.E(i, ' '), z, true);
        invalidate();
    }

    public final void d() {
        ShapeDrawable b0 = svb.b0(ul.M(this.b), this.E);
        if (this.y) {
            setBackground(b0);
            return;
        }
        mwb M = qwb.M(this.x ? svb.ob : svb.Di);
        nvb nvbVar = this.a;
        setBackground(b0);
        qwb.j(this, b0, M, null, nvbVar);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.x = true;
        setFilled(true);
        if (!this.y) {
            this.E = svb.w0(svb.ob, this.a);
            d();
        }
        updateColors();
    }

    public final void f() {
        setRoundRadius(24);
    }

    public final void g(CharSequence charSequence, boolean z) {
        boolean z2 = charSequence != null;
        zn znVar = this.e;
        if (z) {
            znVar.a();
        }
        setContentDescription(charSequence);
        invalidate();
        if (!this.N || z2) {
            znVar.t(charSequence, z, true);
        } else {
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.M = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, 0.0f);
            this.M = ofFloat;
            ofFloat.addUpdateListener(new e61(this, (byte) 3));
            this.M.addListener(new f61(this, (byte) 0));
            this.M.setDuration(200L);
            this.M.setInterpolator(n63.f);
            this.M.start();
        }
        if (this.N || !z2) {
            return;
        }
        this.N = true;
        ValueAnimator valueAnimator2 = this.M;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.M = null;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.L, 1.0f);
        this.M = ofFloat2;
        ofFloat2.addUpdateListener(new e61(this, (byte) 4));
        this.M.setDuration(200L);
        this.M.setInterpolator(n63.f);
        this.M.start();
    }

    public TextPaint getTextPaint() {
        return this.d.a;
    }

    public final void h(CharSequence charSequence, boolean z) {
        i(charSequence, false, true);
    }

    public final void i(CharSequence charSequence, boolean z, boolean z2) {
        zn znVar = this.d;
        if (z) {
            znVar.a();
        }
        znVar.t(charSequence, z, z2);
        setContentDescription(charSequence);
        invalidate();
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.e0;
    }

    public boolean j() {
        return !(this instanceof ek1);
    }

    public final void k() {
        this.b0 = true;
        Drawable mutate = getContext().getDrawable(R.drawable.mini_boost_button).mutate();
        this.c0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(this.E, PorterDuff.Mode.SRC_IN));
    }

    public final void l() {
        this.i0 = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int wrapWidth;
        boolean z;
        float f;
        this.r.draw(canvas);
        if (this.P) {
            boolean z2 = this.R;
            lf6 lf6Var = this.O;
            if (z2) {
                if (lf6Var == null) {
                    lf6 lf6Var2 = new lf6(this.a);
                    this.O = lf6Var2;
                    lf6Var2.setCallback(this);
                    lf6 lf6Var3 = this.O;
                    lf6Var3.t = 2.0f;
                    lf6Var3.D = true;
                    lf6Var3.x.setStrokeWidth(0.0f);
                    this.O.f(svb.r1(0.02f, -1), svb.r1(0.375f, -1));
                }
                lf6 lf6Var4 = this.O;
                lf6Var4.c = -1L;
                lf6Var4.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.O.j(this.b);
                this.O.draw(canvas);
            } else if (lf6Var != null) {
                lf6Var.a();
                this.O.draw(canvas);
                if (this.O.c()) {
                    this.O.b = -1L;
                }
            }
        }
        float f2 = this.Q;
        zn znVar = this.d;
        if (f2 > 0.0f) {
            xj2 xj2Var = this.g0;
            if (xj2Var == null) {
                xj2Var = new xj2(znVar.a.getColor());
                this.g0 = xj2Var;
            }
            if (this.T) {
                xj2Var.setBounds(0, 0, getWidth(), getHeight());
                this.g0.setAlpha((int) (this.Q * 255.0f));
                float T1 = ul.T1(0.6f, 1.0f, this.Q);
                canvas.save();
                canvas.scale(T1, T1, getWidth() / 2.0f, getHeight() / 2.0f);
                this.g0.draw(canvas);
                canvas.restore();
            } else {
                int M = (int) ((1.0f - this.Q) * ul.M(24.0f));
                this.g0.setBounds(0, M, getWidth(), getHeight() + M);
                this.g0.setAlpha((int) (this.Q * 255.0f));
                this.g0.draw(canvas);
            }
            invalidate();
        }
        float f3 = this.Q;
        if (f3 < 1.0f) {
            if (f3 != 0.0f) {
                canvas.save();
                boolean z3 = this.T;
                float f4 = this.Q;
                if (z3) {
                    float f5 = 1.0f - (f4 * 0.2f);
                    canvas.scale(f5, f5, getWidth() / 2.0f, getHeight() / 2.0f);
                } else {
                    canvas.translate(0.0f, (int) (f4 * ul.M(-24.0f)));
                    canvas.scale(1.0f, 1.0f - (this.Q * 0.4f));
                }
                z = true;
            } else {
                z = false;
            }
            float c = znVar.c();
            float e = this.n.e(false, this.h);
            float M2 = this.b0 ? ul.M(12.0f) : 0.0f;
            float M3 = ul.M(15.66f);
            zn znVar2 = this.f;
            float b = b(znVar2.c() + M3, e) + c + M2;
            Rect rect = ul.Q;
            rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - znVar.e) / 2.0f) - ul.M(1.0f)), (int) xg4.e(getMeasuredWidth() - b, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + znVar.e) / 2.0f) - ul.M(1.0f)));
            rect.offset(0, (int) ((-ul.M(7.0f)) * this.L));
            znVar.C = (int) (ul.T1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * this.h0);
            znVar.setBounds(rect);
            znVar.draw(canvas);
            if (this.N) {
                zn znVar3 = this.e;
                b = znVar3.c();
                rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - znVar3.e) / 2.0f) - ul.M(1.0f)), (int) xg4.e(getMeasuredWidth() - b, getWidth(), 2.0f, b), (int) (((getMeasuredHeight() + znVar3.e) / 2.0f) - ul.M(1.0f)));
                rect.offset(0, ul.M(11.0f));
                canvas.save();
                float T12 = ul.T1(0.1f, 1.0f, this.L);
                canvas.scale(T12, T12, rect.centerX(), rect.bottom);
                znVar3.C = (int) (ul.T1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * 200.0f * this.L);
                znVar3.setBounds(rect);
                znVar3.draw(canvas);
                canvas.restore();
            }
            rect.set((int) (iq1.y(getMeasuredWidth(), b, 2.0f, c) + ul.M(this.I ? 5.0f : 2.0f)), (int) ((getMeasuredHeight() - ul.M(18.0f)) / 2.0f), (int) (Math.max(ul.M(9.0f), znVar2.c() + M2) + iq1.y(getMeasuredWidth(), b, 2.0f, c) + ul.M((this.I ? 5 : 2) + 8)), (int) ((ul.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = ul.P;
            rectF.set(rect);
            if (this.U != 1.0f) {
                canvas.save();
                float f6 = this.U;
                canvas.scale(f6, f6, rect.centerX(), rect.centerY());
            }
            if (this.I) {
                f = 0.5f;
                int T13 = (int) (ul.T1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * this.h0 * e * e);
                Paint paint = this.c;
                paint.setAlpha(T13);
                float M4 = ul.M(this.b0 ? 4.0f : 10.0f);
                canvas.drawRoundRect(rectF, M4, M4, paint);
            } else {
                f = 0.5f;
            }
            CharSequence charSequence = znVar2.i;
            rect.offset(-ul.M((charSequence != null ? charSequence.length() : 0) > 1 ? 0.3f : 0.0f), -ul.M(0.4f));
            float z4 = xg4.z(1.0f, this.Q, this.h0, e);
            if (this.I) {
                f = 1.0f;
            }
            znVar2.C = (int) (z4 * f);
            znVar2.setBounds(rect);
            canvas.save();
            if (this.I && this.b0) {
                this.c0.setAlpha((int) ((1.0f - this.Q) * this.h0 * e * 1.0f));
                this.c0.setBounds(ul.M(1.0f) + rect.left, ul.M(2.0f) + rect.top, this.c0.getIntrinsicWidth() + ul.M(1.0f) + rect.left, this.c0.getIntrinsicHeight() + ul.M(2.0f) + rect.top);
                this.c0.draw(canvas);
                canvas.translate(M2 / 2.0f, 0.0f);
            }
            znVar2.draw(canvas);
            canvas.restore();
            if (this.U != 1.0f) {
                canvas.restore();
            }
            if (z) {
                canvas.restore();
            }
        }
        if (!this.w || this.l0 == (wrapWidth = getWrapWidth())) {
            return;
        }
        this.l0 = wrapWidth;
        requestLayout();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.s && isClickable() && getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.w) {
            if (!this.k0) {
                super.onMeasure(i, i2);
                return;
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(Math.max(this.d.c() + getPaddingLeft() + getPaddingRight(), this.j0), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
                return;
            }
        }
        int wrapWidth = getWrapWidth();
        this.l0 = wrapWidth;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(wrapWidth, View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        View view = this.r;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        }
    }

    public void setColor(int i) {
        if (this.s) {
            this.y = true;
            int M = ul.M(this.b);
            this.E = i;
            setBackground(svb.b0(M, i));
            return;
        }
        this.F = true;
        this.d.u(i);
        int r1 = svb.r1(0.1f, i);
        int i2 = this.b;
        this.r.setBackground(svb.Y(r1, i2, i2));
    }

    public void setCountFilled(boolean z) {
        this.I = z;
        float M = ul.M(z ? 12.0f : 14.0f);
        zn znVar = this.f;
        znVar.w(M);
        znVar.u(this.I ? this.E : this.d.a.getColor());
    }

    public void setCounterColor(int i) {
        this.f.u(i);
        this.c0.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.e0 != z) {
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f0 = null;
            }
            float f = this.d0;
            this.e0 = z;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.f0 = ofFloat;
            ofFloat.addUpdateListener(new e61(this, (byte) 1));
            this.f0.start();
        }
        super.setEnabled(z);
    }

    public void setFilled(boolean z) {
        if (this.s == z) {
            return;
        }
        this.s = z;
        zn znVar = this.d;
        if (z) {
            d();
            znVar.x(ul.o());
        } else {
            setBackground(null);
            znVar.x(null);
        }
        updateColors();
    }

    public void setFlickeringLoading(boolean z) {
        this.P = z;
    }

    public void setGlobalAlpha(float f) {
        this.h0 = (int) (f * 255.0f);
    }

    @Override // af6
    public void setLoading(boolean z) {
        if (this.R != z) {
            if (this.P) {
                this.R = z;
                invalidate();
                return;
            }
            ValueAnimator valueAnimator = this.S;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.S = null;
            }
            float f = this.Q;
            this.R = z;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.S = ofFloat;
            ofFloat.addUpdateListener(new e61(this, (byte) 2));
            this.S.addListener(new a8((byte) 10, (Object) this, z));
            this.S.setDuration(this.T ? 240L : 320L);
            this.S.setInterpolator(n63.h);
            this.S.start();
        }
    }

    public void setMinWidth(int i) {
        this.k0 = true;
        this.j0 = i;
    }

    public void setRoundRadius(int i) {
        this.b = i;
        if (this.s) {
            d();
        } else {
            setBackground(null);
        }
        this.r.setBackground(null);
        updateColors();
    }

    public void setScaleLoading(boolean z) {
        this.T = z;
    }

    public void setShowZero(boolean z) {
        this.a0 = z;
    }

    public void setText(CharSequence charSequence) {
        i(charSequence, false, true);
    }

    public void setTextAlpha(float f) {
        this.d.C = (int) (f * 255.0f);
    }

    public void setTextColor(int i) {
        this.G = -1;
        this.F = true;
        zn znVar = this.d;
        znVar.u(i);
        if (this.s) {
            return;
        }
        setRippleColor(svb.r1(0.1f, znVar.a.getColor()));
    }

    public void setTextColorKey(int i) {
        this.G = i;
        this.F = false;
        updateColors();
    }

    public void setUseWrapContent(boolean z) {
        this.w = z;
    }

    public void updateColors() {
        if (!this.y) {
            this.E = svb.w0(this.x ? svb.ob : svb.Di, this.a);
        }
        boolean z = this.F;
        zn znVar = this.d;
        if (!z) {
            int i = this.G;
            if (i < 0) {
                i = this.s ? this.x ? svb.pb : svb.Hi : svb.Di;
            }
            znVar.u(svb.w0(i, this.a));
        }
        if (this.s) {
            setRippleColor(svb.w0(svb.i6, this.a));
        } else if (!this.F) {
            setRippleColor(svb.r1(0.1f, znVar.a.getColor()));
        }
        if (!this.F) {
            this.e.u(svb.w0(this.s ? this.x ? svb.pb : svb.Hi : svb.Di, this.a));
        }
        this.f.u(this.E);
        this.c.setColor(svb.w0(svb.Hi, this.a));
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.O == drawable || this.d == drawable || this.e == drawable || this.f == drawable || super.verifyDrawable(drawable);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    public g61(Context context, nvb nvbVar) {
        this(nvbVar, context, true);
    }
}
