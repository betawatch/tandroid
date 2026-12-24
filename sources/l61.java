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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class l61 extends FrameLayout implements rh6, h0c {
    public int E;
    public boolean F;
    public int G;
    public int H;
    public boolean I;
    public int J;
    public f41 K;
    public float L;
    public ValueAnimator M;
    public boolean N;
    public ci6 O;
    public boolean P;
    public float Q;
    public boolean R;
    public ValueAnimator S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public int W;
    public k0c a;
    public boolean a0;
    public int b;
    public boolean b0;
    public final Paint c;
    public Drawable c0;
    public final io d;
    public float d0;
    public final io e;
    public boolean e0;
    public final io f;
    public ValueAnimator f0;
    public nk2 g0;
    public float h;
    public int h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public int l0;
    public final gn n;
    public final View r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public l61(k0c k0cVar, Context context, boolean z) {
        super(context);
        this.b = 8;
        a73 a73Var = a73.h;
        this.n = new gn(350L, a73Var);
        this.G = -1;
        this.I = true;
        this.J = 0;
        this.L = 0.0f;
        this.Q = 0.0f;
        this.U = 1.0f;
        this.d0 = 1.0f;
        this.e0 = true;
        this.h0 = xw7.d4;
        this.s = z;
        this.a = k0cVar;
        bdf.b(this, 0.02f, 1.2f);
        View view = new View(context);
        this.r = view;
        addView(view, n6f.c(-1.0f, -1));
        if (z) {
            int M = bm.M(8.0f);
            int i = p0c.xi;
            int u0 = p0c.u0(i, k0cVar);
            this.E = u0;
            ShapeDrawable Z = p0c.Z(M, u0);
            n1c M2 = r1c.M(i);
            setBackground(Z);
            r1c.j(this, Z, M2, null, k0cVar);
        }
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(p0c.u0(p0c.Bi, k0cVar));
        io ioVar = new io(true, true, false, false, true);
        this.d = ioVar;
        ioVar.n(0.3f, 250L, a73Var);
        ioVar.setCallback(this);
        ioVar.w(bm.M(14.0f));
        if (z) {
            ioVar.x(bm.o());
        }
        ioVar.b = 1;
        io ioVar2 = new io(j(), true, false);
        this.e = ioVar2;
        ioVar2.n(0.3f, 250L, a73Var);
        ioVar2.setCallback(this);
        ioVar2.w(bm.M(12.0f));
        ioVar2.b = 1;
        io ioVar3 = new io(false, false, true);
        this.f = ioVar3;
        ioVar3.n(0.3f, 250L, a73Var);
        ioVar3.setCallback(this);
        ioVar3.w(bm.M(12.0f));
        ioVar3.x(bm.o());
        ioVar3.t("", true, true);
        ioVar3.b = 1;
        setWillNotDraw(false);
        updateColors();
    }

    private int getWrapWidth() {
        return getPaddingRight() + getPaddingLeft() + ((int) (b(this.f.c() + bm.M(15.66f), this.n.f(false, this.h)) + this.d.c() + (this.b0 ? bm.M(12.0f) : 0.0f)));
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
                view.setBackground(p0c.W(i, i2, i2));
            }
        }
    }

    @Override // rh6
    public final boolean a() {
        return this.R;
    }

    public float b(float f, float f2) {
        return f * f2;
    }

    public final void c(int i, boolean z) {
        byte b = 1;
        io ioVar = this.f;
        if (z) {
            ioVar.a();
            int i2 = this.W;
            if (i != i2 && i > 0 && i2 > 0) {
                ValueAnimator valueAnimator = this.V;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.V = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.V = ofFloat;
                ofFloat.addUpdateListener(new j61(this, (byte) 0));
                this.V.addListener(new k61(this, b));
                o40.p(2.0f, this.V);
                this.V.setDuration(200L);
                this.V.start();
            }
        }
        this.W = i;
        this.h = (i != 0 || this.a0) ? 1.0f : 0.0f;
        ioVar.t(wi6.E(i, ' '), z, true);
        invalidate();
    }

    public final void d() {
        ShapeDrawable Z = p0c.Z(bm.M(this.b), this.E);
        if (this.y) {
            setBackground(Z);
            return;
        }
        n1c M = r1c.M(this.x ? p0c.ib : p0c.xi);
        k0c k0cVar = this.a;
        setBackground(Z);
        r1c.j(this, Z, M, null, k0cVar);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.x = true;
        setFilled(true);
        if (!this.y) {
            this.E = p0c.u0(p0c.ib, this.a);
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
        io ioVar = this.e;
        if (z) {
            ioVar.a();
        }
        setContentDescription(charSequence);
        invalidate();
        if (!this.N || z2) {
            ioVar.t(charSequence, z, true);
        } else {
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.M = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, 0.0f);
            this.M = ofFloat;
            ofFloat.addUpdateListener(new j61(this, (byte) 3));
            this.M.addListener(new k61(this, b));
            this.M.setDuration(200L);
            this.M.setInterpolator(a73.f);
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
        ofFloat2.addUpdateListener(new j61(this, (byte) 4));
        this.M.setDuration(200L);
        this.M.setInterpolator(a73.f);
        this.M.start();
    }

    public TextPaint getTextPaint() {
        return this.d.a;
    }

    public final void h(CharSequence charSequence, boolean z) {
        i(charSequence, false, true);
    }

    public final void i(CharSequence charSequence, boolean z, boolean z2) {
        io ioVar = this.d;
        if (z) {
            ioVar.a();
        }
        ioVar.t(charSequence, z, z2);
        setContentDescription(charSequence);
        invalidate();
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.e0;
    }

    public boolean j() {
        return !(this instanceof hk1);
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
            ci6 ci6Var = this.O;
            if (z2) {
                if (ci6Var == null) {
                    ci6 ci6Var2 = new ci6(this.a);
                    this.O = ci6Var2;
                    ci6Var2.setCallback(this);
                    ci6 ci6Var3 = this.O;
                    ci6Var3.t = 2.0f;
                    ci6Var3.D = true;
                    ci6Var3.x.setStrokeWidth(0.0f);
                    this.O.g(p0c.p1(0.02f, -1), p0c.p1(0.375f, -1));
                }
                ci6 ci6Var4 = this.O;
                ci6Var4.c = -1L;
                ci6Var4.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.O.k(this.b);
                this.O.draw(canvas);
            } else if (ci6Var != null) {
                ci6Var.a();
                this.O.draw(canvas);
                if (this.O.c()) {
                    this.O.b = -1L;
                }
            }
        }
        float f2 = this.Q;
        io ioVar = this.d;
        if (f2 > 0.0f) {
            nk2 nk2Var = this.g0;
            if (nk2Var == null) {
                nk2Var = new nk2(ioVar.a.getColor());
                this.g0 = nk2Var;
            }
            if (this.T) {
                nk2Var.setBounds(0, 0, getWidth(), getHeight());
                this.g0.setAlpha((int) (this.Q * 255.0f));
                float V1 = bm.V1(0.6f, 1.0f, this.Q);
                canvas.save();
                canvas.scale(V1, V1, getWidth() / 2.0f, getHeight() / 2.0f);
                this.g0.draw(canvas);
                canvas.restore();
            } else {
                int M = (int) ((1.0f - this.Q) * bm.M(24.0f));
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
                    canvas.translate(0.0f, (int) (f4 * bm.M(-24.0f)));
                    canvas.scale(1.0f, 1.0f - (this.Q * 0.4f));
                }
                z = true;
            } else {
                z = false;
            }
            float c = ioVar.c();
            float f6 = this.n.f(false, this.h);
            float M2 = this.b0 ? bm.M(12.0f) : 0.0f;
            float M3 = bm.M(15.66f);
            io ioVar2 = this.f;
            float b = b(ioVar2.c() + M3, f6) + c + M2;
            Rect rect = bm.Q;
            rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - ioVar.e) / 2.0f) - bm.M(1.0f)), (int) ho4.w(getMeasuredWidth() - b, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + ioVar.e) / 2.0f) - bm.M(1.0f)));
            rect.offset(0, (int) ((-bm.M(7.0f)) * this.L));
            ioVar.C = (int) (bm.V1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * this.h0);
            ioVar.setBounds(rect);
            ioVar.draw(canvas);
            if (this.N) {
                io ioVar3 = this.e;
                b = ioVar3.c();
                rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - ioVar3.e) / 2.0f) - bm.M(1.0f)), (int) ho4.w(getMeasuredWidth() - b, getWidth(), 2.0f, b), (int) (((getMeasuredHeight() + ioVar3.e) / 2.0f) - bm.M(1.0f)));
                rect.offset(0, bm.M(11.0f));
                canvas.save();
                float V12 = bm.V1(0.1f, 1.0f, this.L);
                canvas.scale(V12, V12, rect.centerX(), rect.bottom);
                ioVar3.C = (int) (bm.V1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * 200.0f * this.L);
                ioVar3.setBounds(rect);
                ioVar3.draw(canvas);
                canvas.restore();
            }
            rect.set((int) (xr1.y(getMeasuredWidth(), b, 2.0f, c) + bm.M(this.I ? 5.0f : 2.0f)), (int) ((getMeasuredHeight() - bm.M(18.0f)) / 2.0f), (int) (Math.max(bm.M(9.0f), ioVar2.c() + M2) + xr1.y(getMeasuredWidth(), b, 2.0f, c) + bm.M((this.I ? 5 : 2) + 8)), (int) ((bm.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = bm.P;
            rectF.set(rect);
            if (this.U != 1.0f) {
                canvas.save();
                float f7 = this.U;
                canvas.scale(f7, f7, rect.centerX(), rect.centerY());
            }
            if (this.I) {
                f = 0.5f;
                int V13 = (int) (bm.V1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * this.h0 * f6 * f6);
                Paint paint = this.c;
                paint.setAlpha(V13);
                float M4 = bm.M(this.b0 ? 4.0f : 10.0f);
                canvas.drawRoundRect(rectF, M4, M4, paint);
            } else {
                f = 0.5f;
            }
            CharSequence charSequence = ioVar2.i;
            rect.offset(-bm.M((charSequence != null ? charSequence.length() : 0) > 1 ? 0.3f : 0.0f), -bm.M(0.4f));
            float f8 = ho4.f(1.0f, this.Q, this.h0, f6);
            if (this.I) {
                f = 1.0f;
            }
            ioVar2.C = (int) (f8 * f);
            ioVar2.setBounds(rect);
            canvas.save();
            if (this.I && this.b0) {
                this.c0.setAlpha((int) ((1.0f - this.Q) * this.h0 * f6 * 1.0f));
                this.c0.setBounds(bm.M(1.0f) + rect.left, bm.M(2.0f) + rect.top, this.c0.getIntrinsicWidth() + bm.M(1.0f) + rect.left, this.c0.getIntrinsicHeight() + bm.M(2.0f) + rect.top);
                this.c0.draw(canvas);
                canvas.translate(M2 / 2.0f, 0.0f);
            }
            ioVar2.draw(canvas);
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
            int M = bm.M(this.b);
            this.E = i;
            setBackground(p0c.Z(M, i));
            return;
        }
        this.F = true;
        this.d.u(i);
        int p1 = p0c.p1(0.1f, i);
        int i2 = this.b;
        this.r.setBackground(p0c.W(p1, i2, i2));
    }

    public void setCountFilled(boolean z) {
        this.I = z;
        float M = bm.M(z ? 12.0f : 14.0f);
        io ioVar = this.f;
        ioVar.w(M);
        ioVar.u(this.I ? this.E : this.d.a.getColor());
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
            ofFloat.addUpdateListener(new j61(this, (byte) 1));
            this.f0.start();
        }
        super.setEnabled(z);
    }

    public void setFilled(boolean z) {
        if (this.s == z) {
            return;
        }
        this.s = z;
        io ioVar = this.d;
        if (z) {
            d();
            ioVar.x(bm.o());
        } else {
            setBackground(null);
            ioVar.x(null);
        }
        updateColors();
    }

    public void setFlickeringLoading(boolean z) {
        this.P = z;
    }

    public void setGlobalAlpha(float f) {
        this.h0 = (int) (f * 255.0f);
    }

    @Override // rh6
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
            ofFloat.addUpdateListener(new j61(this, (byte) 2));
            this.S.addListener(new a8((byte) 9, (Object) this, z));
            this.S.setDuration(this.T ? 240L : 320L);
            this.S.setInterpolator(a73.h);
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
        io ioVar = this.d;
        ioVar.u(i);
        if (this.s) {
            return;
        }
        setRippleColor(p0c.p1(0.1f, ioVar.a.getColor()));
    }

    public void setTextColorKey(int i) {
        this.G = i;
        this.F = false;
        updateColors();
    }

    public void setUseWrapContent(boolean z) {
        this.w = z;
    }

    @Override // h0c
    public void updateColors() {
        if (!this.y) {
            this.E = p0c.u0(this.x ? p0c.ib : p0c.xi, this.a);
        }
        boolean z = this.F;
        io ioVar = this.d;
        if (!z) {
            int i = this.G;
            if (i < 0) {
                i = this.s ? this.x ? p0c.jb : p0c.Bi : p0c.xi;
            }
            ioVar.u(p0c.u0(i, this.a));
        }
        if (this.s) {
            setRippleColor(p0c.u0(p0c.c6, this.a));
        } else if (!this.F) {
            setRippleColor(p0c.p1(0.1f, ioVar.a.getColor()));
        }
        if (!this.F) {
            this.e.u(p0c.u0(this.s ? this.x ? p0c.jb : p0c.Bi : p0c.xi, this.a));
        }
        this.f.u(this.E);
        this.c.setColor(p0c.u0(p0c.Bi, this.a));
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.O == drawable || this.d == drawable || this.e == drawable || this.f == drawable || super.verifyDrawable(drawable);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    public l61(Context context, k0c k0cVar) {
        this(k0cVar, context, true);
    }
}
