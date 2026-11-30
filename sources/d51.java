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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class d51 extends FrameLayout implements ob6, hqb {
    public int E;
    public boolean F;
    public int G;
    public int H;
    public boolean I;
    public int J;
    public a31 K;
    public float L;
    public ValueAnimator M;
    public boolean N;
    public zb6 O;
    public boolean P;
    public float Q;
    public boolean R;
    public ValueAnimator S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public int W;
    public kqb a;
    public boolean a0;
    public int b;
    public boolean b0;
    public final Paint c;
    public Drawable c0;
    public final gn d;
    public float d0;
    public final gn e;
    public boolean e0;
    public final gn f;
    public ValueAnimator f0;
    public li2 g0;
    public float h;
    public int h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public int l0;
    public final lm n;
    public final View r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public d51(kqb kqbVar, Context context, boolean z) {
        super(context);
        this.b = 8;
        t43 t43Var = t43.h;
        this.n = new lm(350L, t43Var);
        this.G = -1;
        this.I = true;
        this.J = 0;
        this.L = 0.0f;
        this.Q = 0.0f;
        this.U = 1.0f;
        this.d0 = 1.0f;
        this.e0 = true;
        this.h0 = ep7.d4;
        this.s = z;
        this.a = kqbVar;
        g1f.b(this, 0.02f, 1.2f);
        View view = new View(context);
        this.r = view;
        addView(view, que.c(-1.0f, -1));
        if (z) {
            int M = gl.M(8.0f);
            int i = pqb.Fi;
            int v0 = pqb.v0(i, kqbVar);
            this.E = v0;
            ShapeDrawable b0 = pqb.b0(M, v0);
            jrb M2 = nrb.M(i);
            setBackground(b0);
            nrb.j(this, b0, M2, null, kqbVar);
        }
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(pqb.v0(pqb.Ji, kqbVar));
        gn gnVar = new gn(true, true, false, false, true);
        this.d = gnVar;
        gnVar.n(0.3f, 250L, t43Var);
        gnVar.setCallback(this);
        gnVar.w(gl.M(14.0f));
        if (z) {
            gnVar.x(gl.o());
        }
        gnVar.b = 1;
        gn gnVar2 = new gn(j(), true, false);
        this.e = gnVar2;
        gnVar2.n(0.3f, 250L, t43Var);
        gnVar2.setCallback(this);
        gnVar2.w(gl.M(12.0f));
        gnVar2.b = 1;
        gn gnVar3 = new gn(false, false, true);
        this.f = gnVar3;
        gnVar3.n(0.3f, 250L, t43Var);
        gnVar3.setCallback(this);
        gnVar3.w(gl.M(12.0f));
        gnVar3.x(gl.o());
        gnVar3.t("", true, true);
        gnVar3.b = 1;
        setWillNotDraw(false);
        updateColors();
    }

    private int getWrapWidth() {
        return getPaddingRight() + getPaddingLeft() + ((int) (b(this.f.c() + gl.M(15.66f), this.n.e(false, this.h)) + this.d.c() + (this.b0 ? gl.M(12.0f) : 0.0f)));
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
                view.setBackground(pqb.Y(i, i2, i2));
            }
        }
    }

    @Override // ob6
    public final boolean a() {
        return this.R;
    }

    public float b(float f, float f2) {
        return f * f2;
    }

    public final void c(int i, boolean z) {
        gn gnVar = this.f;
        if (z) {
            gnVar.a();
            int i2 = this.W;
            if (i != i2 && i > 0 && i2 > 0) {
                ValueAnimator valueAnimator = this.V;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.V = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.V = ofFloat;
                ofFloat.addUpdateListener(new b51(this, (byte) 0));
                this.V.addListener(new c51(this, (byte) 1));
                b00.o(2.0f, this.V);
                this.V.setDuration(200L);
                this.V.start();
            }
        }
        this.W = i;
        this.h = (i != 0 || this.a0) ? 1.0f : 0.0f;
        gnVar.t(sc6.E(i, ' '), z, true);
        invalidate();
    }

    public final void d() {
        ShapeDrawable b0 = pqb.b0(gl.M(this.b), this.E);
        if (this.y) {
            setBackground(b0);
            return;
        }
        jrb M = nrb.M(this.x ? pqb.ob : pqb.Fi);
        kqb kqbVar = this.a;
        setBackground(b0);
        nrb.j(this, b0, M, null, kqbVar);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.x = true;
        setFilled(true);
        if (!this.y) {
            this.E = pqb.v0(pqb.ob, this.a);
            d();
        }
        updateColors();
    }

    public final void f() {
        setRoundRadius(24);
    }

    public final void g(CharSequence charSequence, boolean z) {
        boolean z2 = charSequence != null;
        gn gnVar = this.e;
        if (z) {
            gnVar.a();
        }
        setContentDescription(charSequence);
        invalidate();
        if (!this.N || z2) {
            gnVar.t(charSequence, z, true);
        } else {
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.M = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, 0.0f);
            this.M = ofFloat;
            ofFloat.addUpdateListener(new b51(this, (byte) 3));
            this.M.addListener(new c51(this, (byte) 0));
            this.M.setDuration(200L);
            this.M.setInterpolator(t43.f);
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
        ofFloat2.addUpdateListener(new b51(this, (byte) 4));
        this.M.setDuration(200L);
        this.M.setInterpolator(t43.f);
        this.M.start();
    }

    public TextPaint getTextPaint() {
        return this.d.a;
    }

    public final void h(CharSequence charSequence, boolean z) {
        i(charSequence, false, true);
    }

    public final void i(CharSequence charSequence, boolean z, boolean z2) {
        gn gnVar = this.d;
        if (z) {
            gnVar.a();
        }
        gnVar.t(charSequence, z, z2);
        setContentDescription(charSequence);
        invalidate();
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.e0;
    }

    public boolean j() {
        return !(this instanceof zi1);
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
            zb6 zb6Var = this.O;
            if (z2) {
                if (zb6Var == null) {
                    zb6 zb6Var2 = new zb6(this.a);
                    this.O = zb6Var2;
                    zb6Var2.setCallback(this);
                    zb6 zb6Var3 = this.O;
                    zb6Var3.t = 2.0f;
                    zb6Var3.D = true;
                    zb6Var3.x.setStrokeWidth(0.0f);
                    this.O.f(pqb.p1(0.02f, -1), pqb.p1(0.375f, -1));
                }
                zb6 zb6Var4 = this.O;
                zb6Var4.c = -1L;
                zb6Var4.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.O.j(this.b);
                this.O.draw(canvas);
            } else if (zb6Var != null) {
                zb6Var.a();
                this.O.draw(canvas);
                if (this.O.c()) {
                    this.O.b = -1L;
                }
            }
        }
        float f2 = this.Q;
        gn gnVar = this.d;
        if (f2 > 0.0f) {
            li2 li2Var = this.g0;
            if (li2Var == null) {
                li2Var = new li2(gnVar.a.getColor());
                this.g0 = li2Var;
            }
            if (this.T) {
                li2Var.setBounds(0, 0, getWidth(), getHeight());
                this.g0.setAlpha((int) (this.Q * 255.0f));
                float S1 = gl.S1(0.6f, 1.0f, this.Q);
                canvas.save();
                canvas.scale(S1, S1, getWidth() / 2.0f, getHeight() / 2.0f);
                this.g0.draw(canvas);
                canvas.restore();
            } else {
                int M = (int) ((1.0f - this.Q) * gl.M(24.0f));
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
                    canvas.translate(0.0f, (int) (f4 * gl.M(-24.0f)));
                    canvas.scale(1.0f, 1.0f - (this.Q * 0.4f));
                }
                z = true;
            } else {
                z = false;
            }
            float c = gnVar.c();
            float e = this.n.e(false, this.h);
            float M2 = this.b0 ? gl.M(12.0f) : 0.0f;
            float M3 = gl.M(15.66f);
            gn gnVar2 = this.f;
            float b = b(gnVar2.c() + M3, e) + c + M2;
            Rect rect = gl.Q;
            rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - gnVar.e) / 2.0f) - gl.M(1.0f)), (int) me4.e(getMeasuredWidth() - b, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + gnVar.e) / 2.0f) - gl.M(1.0f)));
            rect.offset(0, (int) ((-gl.M(7.0f)) * this.L));
            gnVar.C = (int) (gl.S1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * this.h0);
            gnVar.setBounds(rect);
            gnVar.draw(canvas);
            if (this.N) {
                gn gnVar3 = this.e;
                b = gnVar3.c();
                rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - gnVar3.e) / 2.0f) - gl.M(1.0f)), (int) me4.e(getMeasuredWidth() - b, getWidth(), 2.0f, b), (int) (((getMeasuredHeight() + gnVar3.e) / 2.0f) - gl.M(1.0f)));
                rect.offset(0, gl.M(11.0f));
                canvas.save();
                float S12 = gl.S1(0.1f, 1.0f, this.L);
                canvas.scale(S12, S12, rect.centerX(), rect.bottom);
                gnVar3.C = (int) (gl.S1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * 200.0f * this.L);
                gnVar3.setBounds(rect);
                gnVar3.draw(canvas);
                canvas.restore();
            }
            rect.set((int) (dp1.z(getMeasuredWidth(), b, 2.0f, c) + gl.M(this.I ? 5.0f : 2.0f)), (int) ((getMeasuredHeight() - gl.M(18.0f)) / 2.0f), (int) (Math.max(gl.M(9.0f), gnVar2.c() + M2) + dp1.z(getMeasuredWidth(), b, 2.0f, c) + gl.M((this.I ? 5 : 2) + 8)), (int) ((gl.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = gl.P;
            rectF.set(rect);
            if (this.U != 1.0f) {
                canvas.save();
                float f6 = this.U;
                canvas.scale(f6, f6, rect.centerX(), rect.centerY());
            }
            if (this.I) {
                f = 0.5f;
                int S13 = (int) (gl.S1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * this.h0 * e * e);
                Paint paint = this.c;
                paint.setAlpha(S13);
                float M4 = gl.M(this.b0 ? 4.0f : 10.0f);
                canvas.drawRoundRect(rectF, M4, M4, paint);
            } else {
                f = 0.5f;
            }
            CharSequence charSequence = gnVar2.i;
            rect.offset(-gl.M((charSequence != null ? charSequence.length() : 0) > 1 ? 0.3f : 0.0f), -gl.M(0.4f));
            float z4 = me4.z(1.0f, this.Q, this.h0, e);
            if (this.I) {
                f = 1.0f;
            }
            gnVar2.C = (int) (z4 * f);
            gnVar2.setBounds(rect);
            canvas.save();
            if (this.I && this.b0) {
                this.c0.setAlpha((int) ((1.0f - this.Q) * this.h0 * e * 1.0f));
                this.c0.setBounds(gl.M(1.0f) + rect.left, gl.M(2.0f) + rect.top, this.c0.getIntrinsicWidth() + gl.M(1.0f) + rect.left, this.c0.getIntrinsicHeight() + gl.M(2.0f) + rect.top);
                this.c0.draw(canvas);
                canvas.translate(M2 / 2.0f, 0.0f);
            }
            gnVar2.draw(canvas);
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
            int M = gl.M(this.b);
            this.E = i;
            setBackground(pqb.b0(M, i));
            return;
        }
        this.F = true;
        this.d.u(i);
        int p1 = pqb.p1(0.1f, i);
        int i2 = this.b;
        this.r.setBackground(pqb.Y(p1, i2, i2));
    }

    public void setCountFilled(boolean z) {
        this.I = z;
        float M = gl.M(z ? 12.0f : 14.0f);
        gn gnVar = this.f;
        gnVar.w(M);
        gnVar.u(this.I ? this.E : this.d.a.getColor());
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
            ofFloat.addUpdateListener(new b51(this, (byte) 1));
            this.f0.start();
        }
        super.setEnabled(z);
    }

    public void setFilled(boolean z) {
        if (this.s == z) {
            return;
        }
        this.s = z;
        gn gnVar = this.d;
        if (z) {
            d();
            gnVar.x(gl.o());
        } else {
            setBackground(null);
            gnVar.x(null);
        }
        updateColors();
    }

    public void setFlickeringLoading(boolean z) {
        this.P = z;
    }

    public void setGlobalAlpha(float f) {
        this.h0 = (int) (f * 255.0f);
    }

    @Override // ob6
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
            ofFloat.addUpdateListener(new b51(this, (byte) 2));
            this.S.addListener(new y7((byte) 10, (Object) this, z));
            this.S.setDuration(this.T ? 240L : 320L);
            this.S.setInterpolator(t43.h);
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
        gn gnVar = this.d;
        gnVar.u(i);
        if (this.s) {
            return;
        }
        setRippleColor(pqb.p1(0.1f, gnVar.a.getColor()));
    }

    public void setTextColorKey(int i) {
        this.G = i;
        this.F = false;
        updateColors();
    }

    public void setUseWrapContent(boolean z) {
        this.w = z;
    }

    @Override // hqb
    public void updateColors() {
        if (!this.y) {
            this.E = pqb.v0(this.x ? pqb.ob : pqb.Fi, this.a);
        }
        boolean z = this.F;
        gn gnVar = this.d;
        if (!z) {
            int i = this.G;
            if (i < 0) {
                i = this.s ? this.x ? pqb.pb : pqb.Ji : pqb.Fi;
            }
            gnVar.u(pqb.v0(i, this.a));
        }
        if (this.s) {
            setRippleColor(pqb.v0(pqb.i6, this.a));
        } else if (!this.F) {
            setRippleColor(pqb.p1(0.1f, gnVar.a.getColor()));
        }
        if (!this.F) {
            this.e.u(pqb.v0(this.s ? this.x ? pqb.pb : pqb.Ji : pqb.Fi, this.a));
        }
        this.f.u(this.E);
        this.c.setColor(pqb.v0(pqb.Ji, this.a));
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.O == drawable || this.d == drawable || this.e == drawable || this.f == drawable || super.verifyDrawable(drawable);
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public d51(Context context, kqb kqbVar) {
        this(kqbVar, context, true);
    }
}
