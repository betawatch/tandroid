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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class e61 extends FrameLayout implements tb6, xue {
    public int H;
    public boolean I;
    public int J;
    public int K;
    public boolean L;
    public int M;
    public k11 N;
    public float O;
    public ValueAnimator P;
    public boolean Q;
    public ec6 R;
    public boolean S;
    public float T;
    public boolean U;
    public ValueAnimator V;
    public boolean W;
    public ave a;
    public float a0;
    public int b;
    public ValueAnimator b0;
    public final Paint c;
    public int c0;
    public final wo d;
    public boolean d0;
    public final wo e;
    public boolean e0;
    public final wo f;
    public Drawable f0;
    public float g0;
    public float h;
    public boolean h0;
    public ValueAnimator i0;
    public qh2 j0;
    public int k0;
    public boolean l0;
    public int m0;
    public final un n;
    public boolean n0;
    public int o0;
    public final View r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public e61(ave aveVar, Context context, boolean z) {
        super(context);
        this.b = 8;
        q33 q33Var = q33.h;
        this.n = new un(350L, q33Var);
        this.J = -1;
        this.L = true;
        this.M = 0;
        this.O = 0.0f;
        this.T = 0.0f;
        this.a0 = 1.0f;
        this.g0 = 1.0f;
        this.h0 = true;
        this.k0 = jq7.d4;
        this.s = z;
        this.a = aveVar;
        bai.b(this, 0.02f, 1.2f);
        View view = new View(context);
        this.r = view;
        addView(view, f2i.c(-1.0f, -1));
        if (z) {
            int M = pm.M(8.0f);
            int i = eve.xi;
            int u0 = eve.u0(i, aveVar);
            this.H = u0;
            ShapeDrawable Z = eve.Z(M, u0);
            bwe M2 = fwe.M(i);
            setBackground(Z);
            fwe.j(this, Z, M2, null, aveVar);
        }
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(eve.u0(eve.Bi, aveVar));
        wo woVar = new wo(true, true, false, false, true);
        this.d = woVar;
        woVar.n(0.3f, 250L, q33Var);
        woVar.setCallback(this);
        woVar.w(pm.M(14.0f));
        if (z) {
            woVar.x(pm.o());
        }
        woVar.b = 1;
        wo woVar2 = new wo(j(), true, false);
        this.e = woVar2;
        woVar2.n(0.3f, 250L, q33Var);
        woVar2.setCallback(this);
        woVar2.w(pm.M(12.0f));
        woVar2.b = 1;
        wo woVar3 = new wo(false, false, true);
        this.f = woVar3;
        woVar3.n(0.3f, 250L, q33Var);
        woVar3.setCallback(this);
        woVar3.w(pm.M(12.0f));
        woVar3.x(pm.o());
        woVar3.t("", true, true);
        woVar3.b = 1;
        setWillNotDraw(false);
        updateColors();
    }

    private int getWrapWidth() {
        return getPaddingRight() + getPaddingLeft() + ((int) (b(this.f.c() + pm.M(15.66f), this.n.f(false, this.h)) + this.d.c() + (this.e0 ? pm.M(12.0f) : 0.0f)));
    }

    private void setRippleColor(int i) {
        View view = this.r;
        Drawable background = view.getBackground();
        if (background == null || this.K != i) {
            this.K = i;
            if (background instanceof RippleDrawable) {
                ((RippleDrawable) background).setColor(ColorStateList.valueOf(i));
            } else {
                int i2 = this.b;
                view.setBackground(eve.W(i, i2, i2));
            }
        }
    }

    @Override // tb6
    public final boolean a() {
        return this.U;
    }

    public float b(float f, float f2) {
        return f * f2;
    }

    public final void c(int i, boolean z) {
        byte b = 1;
        wo woVar = this.f;
        if (z) {
            woVar.a();
            int i2 = this.c0;
            if (i != i2 && i > 0 && i2 > 0) {
                ValueAnimator valueAnimator = this.b0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.b0 = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.b0 = ofFloat;
                ofFloat.addUpdateListener(new c61(this, (byte) 0));
                this.b0.addListener(new d61(this, b));
                b50.p(2.0f, this.b0);
                this.b0.setDuration(200L);
                this.b0.start();
            }
        }
        this.c0 = i;
        this.h = (i != 0 || this.d0) ? 1.0f : 0.0f;
        woVar.t(md6.E(i, ' '), z, true);
        invalidate();
    }

    public final void d() {
        ShapeDrawable Z = eve.Z(pm.M(this.b), this.H);
        if (this.y) {
            setBackground(Z);
            return;
        }
        bwe M = fwe.M(this.x ? eve.ib : eve.xi);
        ave aveVar = this.a;
        setBackground(Z);
        fwe.j(this, Z, M, null, aveVar);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.x = true;
        setFilled(true);
        if (!this.y) {
            this.H = eve.u0(eve.ib, this.a);
            d();
        }
        updateColors();
    }

    public final void f() {
        setRoundRadius(24);
    }

    public final void g(CharSequence charSequence, boolean z) {
        byte b = 0;
        boolean z2 = charSequence != null;
        wo woVar = this.e;
        if (z) {
            woVar.a();
        }
        setContentDescription(charSequence);
        invalidate();
        if (!this.Q || z2) {
            woVar.t(charSequence, z, true);
        } else {
            ValueAnimator valueAnimator = this.P;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.P = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.O, 0.0f);
            this.P = ofFloat;
            ofFloat.addUpdateListener(new c61(this, (byte) 3));
            this.P.addListener(new d61(this, b));
            this.P.setDuration(200L);
            this.P.setInterpolator(q33.f);
            this.P.start();
        }
        if (this.Q || !z2) {
            return;
        }
        this.Q = true;
        ValueAnimator valueAnimator2 = this.P;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.P = null;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.O, 1.0f);
        this.P = ofFloat2;
        ofFloat2.addUpdateListener(new c61(this, (byte) 4));
        this.P.setDuration(200L);
        this.P.setInterpolator(q33.f);
        this.P.start();
    }

    public TextPaint getTextPaint() {
        return this.d.a;
    }

    public final void h(CharSequence charSequence, boolean z) {
        i(charSequence, false, true);
    }

    public final void i(CharSequence charSequence, boolean z, boolean z2) {
        wo woVar = this.d;
        if (z) {
            woVar.a();
        }
        woVar.t(charSequence, z, z2);
        setContentDescription(charSequence);
        invalidate();
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.h0;
    }

    public boolean j() {
        return !(this instanceof pj1);
    }

    public final void k() {
        this.e0 = true;
        Drawable mutate = getContext().getDrawable(R.drawable.mini_boost_button).mutate();
        this.f0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(this.H, PorterDuff.Mode.SRC_IN));
    }

    public final void l() {
        this.l0 = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int wrapWidth;
        boolean z;
        float f;
        this.r.draw(canvas);
        if (this.S) {
            boolean z2 = this.U;
            ec6 ec6Var = this.R;
            if (z2) {
                if (ec6Var == null) {
                    ec6 ec6Var2 = new ec6(this.a);
                    this.R = ec6Var2;
                    ec6Var2.setCallback(this);
                    ec6 ec6Var3 = this.R;
                    ec6Var3.t = 2.0f;
                    ec6Var3.D = true;
                    ec6Var3.x.setStrokeWidth(0.0f);
                    this.R.f(eve.q1(0.02f, -1), eve.q1(0.375f, -1));
                }
                ec6 ec6Var4 = this.R;
                ec6Var4.c = -1L;
                ec6Var4.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.R.j(this.b);
                this.R.draw(canvas);
            } else if (ec6Var != null) {
                ec6Var.a();
                this.R.draw(canvas);
                if (this.R.c()) {
                    this.R.b = -1L;
                }
            }
        }
        float f2 = this.T;
        wo woVar = this.d;
        if (f2 > 0.0f) {
            qh2 qh2Var = this.j0;
            if (qh2Var == null) {
                qh2Var = new qh2(woVar.a.getColor());
                this.j0 = qh2Var;
            }
            if (this.W) {
                qh2Var.setBounds(0, 0, getWidth(), getHeight());
                this.j0.setAlpha((int) (this.T * 255.0f));
                float V1 = pm.V1(0.6f, 1.0f, this.T);
                canvas.save();
                canvas.scale(V1, V1, getWidth() / 2.0f, getHeight() / 2.0f);
                this.j0.draw(canvas);
                canvas.restore();
            } else {
                int M = (int) ((1.0f - this.T) * pm.M(24.0f));
                this.j0.setBounds(0, M, getWidth(), getHeight() + M);
                this.j0.setAlpha((int) (this.T * 255.0f));
                this.j0.draw(canvas);
            }
            invalidate();
        }
        float f3 = this.T;
        if (f3 < 1.0f) {
            if (f3 != 0.0f) {
                canvas.save();
                boolean z3 = this.W;
                float f4 = this.T;
                if (z3) {
                    float f5 = 1.0f - (f4 * 0.2f);
                    canvas.scale(f5, f5, getWidth() / 2.0f, getHeight() / 2.0f);
                } else {
                    canvas.translate(0.0f, (int) (f4 * pm.M(-24.0f)));
                    canvas.scale(1.0f, 1.0f - (this.T * 0.4f));
                }
                z = true;
            } else {
                z = false;
            }
            float c = woVar.c();
            float f6 = this.n.f(false, this.h);
            float M2 = this.e0 ? pm.M(12.0f) : 0.0f;
            float M3 = pm.M(15.66f);
            wo woVar2 = this.f;
            float b = b(woVar2.c() + M3, f6) + c + M2;
            Rect rect = pm.Q;
            rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - woVar.e) / 2.0f) - pm.M(1.0f)), (int) vd4.y(getMeasuredWidth() - b, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + woVar.e) / 2.0f) - pm.M(1.0f)));
            rect.offset(0, (int) ((-pm.M(7.0f)) * this.O));
            woVar.C = (int) (pm.V1(0.5f, 1.0f, this.g0) * (1.0f - this.T) * this.k0);
            woVar.setBounds(rect);
            woVar.draw(canvas);
            if (this.Q) {
                wo woVar3 = this.e;
                b = woVar3.c();
                rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - woVar3.e) / 2.0f) - pm.M(1.0f)), (int) vd4.y(getMeasuredWidth() - b, getWidth(), 2.0f, b), (int) (((getMeasuredHeight() + woVar3.e) / 2.0f) - pm.M(1.0f)));
                rect.offset(0, pm.M(11.0f));
                canvas.save();
                float V12 = pm.V1(0.1f, 1.0f, this.O);
                canvas.scale(V12, V12, rect.centerX(), rect.bottom);
                woVar3.C = (int) (pm.V1(0.5f, 1.0f, this.g0) * (1.0f - this.T) * 200.0f * this.O);
                woVar3.setBounds(rect);
                woVar3.draw(canvas);
                canvas.restore();
            }
            rect.set((int) (op1.x(getMeasuredWidth(), b, 2.0f, c) + pm.M(this.L ? 5.0f : 2.0f)), (int) ((getMeasuredHeight() - pm.M(18.0f)) / 2.0f), (int) (Math.max(pm.M(9.0f), woVar2.c() + M2) + op1.x(getMeasuredWidth(), b, 2.0f, c) + pm.M((this.L ? 5 : 2) + 8)), (int) ((pm.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = pm.P;
            rectF.set(rect);
            if (this.a0 != 1.0f) {
                canvas.save();
                float f7 = this.a0;
                canvas.scale(f7, f7, rect.centerX(), rect.centerY());
            }
            if (this.L) {
                f = 0.5f;
                int V13 = (int) (pm.V1(0.5f, 1.0f, this.g0) * (1.0f - this.T) * this.k0 * f6 * f6);
                Paint paint = this.c;
                paint.setAlpha(V13);
                float M4 = pm.M(this.e0 ? 4.0f : 10.0f);
                canvas.drawRoundRect(rectF, M4, M4, paint);
            } else {
                f = 0.5f;
            }
            CharSequence charSequence = woVar2.i;
            rect.offset(-pm.M((charSequence != null ? charSequence.length() : 0) > 1 ? 0.3f : 0.0f), -pm.M(0.4f));
            float g = vd4.g(1.0f, this.T, this.k0, f6);
            if (this.L) {
                f = 1.0f;
            }
            woVar2.C = (int) (g * f);
            woVar2.setBounds(rect);
            canvas.save();
            if (this.L && this.e0) {
                this.f0.setAlpha((int) ((1.0f - this.T) * this.k0 * f6 * 1.0f));
                this.f0.setBounds(pm.M(1.0f) + rect.left, pm.M(2.0f) + rect.top, this.f0.getIntrinsicWidth() + pm.M(1.0f) + rect.left, this.f0.getIntrinsicHeight() + pm.M(2.0f) + rect.top);
                this.f0.draw(canvas);
                canvas.translate(M2 / 2.0f, 0.0f);
            }
            woVar2.draw(canvas);
            canvas.restore();
            if (this.a0 != 1.0f) {
                canvas.restore();
            }
            if (z) {
                canvas.restore();
            }
        }
        if (!this.w || this.o0 == (wrapWidth = getWrapWidth())) {
            return;
        }
        this.o0 = wrapWidth;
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
            if (!this.n0) {
                super.onMeasure(i, i2);
                return;
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(Math.max(this.d.c() + getPaddingLeft() + getPaddingRight(), this.m0), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
                return;
            }
        }
        int wrapWidth = getWrapWidth();
        this.o0 = wrapWidth;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(wrapWidth, View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        View view = this.r;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        }
    }

    public void setColor(int i) {
        if (this.s) {
            this.y = true;
            int M = pm.M(this.b);
            this.H = i;
            setBackground(eve.Z(M, i));
            return;
        }
        this.I = true;
        this.d.u(i);
        int q1 = eve.q1(0.1f, i);
        int i2 = this.b;
        this.r.setBackground(eve.W(q1, i2, i2));
    }

    public void setCountFilled(boolean z) {
        this.L = z;
        float M = pm.M(z ? 12.0f : 14.0f);
        wo woVar = this.f;
        woVar.w(M);
        woVar.u(this.L ? this.H : this.d.a.getColor());
    }

    public void setCounterColor(int i) {
        this.f.u(i);
        this.f0.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.h0 != z) {
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.i0 = null;
            }
            float f = this.g0;
            this.h0 = z;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.i0 = ofFloat;
            ofFloat.addUpdateListener(new c61(this, (byte) 1));
            this.i0.start();
        }
        super.setEnabled(z);
    }

    public void setFilled(boolean z) {
        if (this.s == z) {
            return;
        }
        this.s = z;
        wo woVar = this.d;
        if (z) {
            d();
            woVar.x(pm.o());
        } else {
            setBackground(null);
            woVar.x(null);
        }
        updateColors();
    }

    public void setFlickeringLoading(boolean z) {
        this.S = z;
    }

    public void setGlobalAlpha(float f) {
        this.k0 = (int) (f * 255.0f);
    }

    @Override // tb6
    public void setLoading(boolean z) {
        if (this.U != z) {
            if (this.S) {
                this.U = z;
                invalidate();
                return;
            }
            ValueAnimator valueAnimator = this.V;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V = null;
            }
            float f = this.T;
            this.U = z;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.V = ofFloat;
            ofFloat.addUpdateListener(new c61(this, (byte) 2));
            this.V.addListener(new a8((Object) this, z, (byte) 9));
            this.V.setDuration(this.W ? 240L : 320L);
            this.V.setInterpolator(q33.h);
            this.V.start();
        }
    }

    public void setMinWidth(int i) {
        this.n0 = true;
        this.m0 = i;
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
        this.W = z;
    }

    public void setShowZero(boolean z) {
        this.d0 = z;
    }

    public void setText(CharSequence charSequence) {
        i(charSequence, false, true);
    }

    public void setTextAlpha(float f) {
        this.d.C = (int) (f * 255.0f);
    }

    public void setTextColor(int i) {
        this.J = -1;
        this.I = true;
        wo woVar = this.d;
        woVar.u(i);
        if (this.s) {
            return;
        }
        setRippleColor(eve.q1(0.1f, woVar.a.getColor()));
    }

    public void setTextColorKey(int i) {
        this.J = i;
        this.I = false;
        updateColors();
    }

    public void setUseWrapContent(boolean z) {
        this.w = z;
    }

    @Override // xue
    public void updateColors() {
        if (!this.y) {
            this.H = eve.u0(this.x ? eve.ib : eve.xi, this.a);
        }
        boolean z = this.I;
        wo woVar = this.d;
        if (!z) {
            int i = this.J;
            if (i < 0) {
                i = this.s ? this.x ? eve.jb : eve.Bi : eve.xi;
            }
            woVar.u(eve.u0(i, this.a));
        }
        if (this.s) {
            setRippleColor(eve.u0(eve.c6, this.a));
        } else if (!this.I) {
            setRippleColor(eve.q1(0.1f, woVar.a.getColor()));
        }
        if (!this.I) {
            this.e.u(eve.u0(this.s ? this.x ? eve.jb : eve.Bi : eve.xi, this.a));
        }
        this.f.u(this.H);
        this.c.setColor(eve.u0(eve.Bi, this.a));
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.R == drawable || this.d == drawable || this.e == drawable || this.f == drawable || super.verifyDrawable(drawable);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public e61(Context context, ave aveVar) {
        this(aveVar, context, true);
    }
}
