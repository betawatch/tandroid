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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class a61 extends FrameLayout implements je6, otb {
    public int E;
    public boolean F;
    public int G;
    public int H;
    public boolean I;
    public int J;
    public x31 K;
    public float L;
    public ValueAnimator M;
    public boolean N;
    public ue6 O;
    public boolean P;
    public float Q;
    public boolean R;
    public ValueAnimator S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public int W;
    public rtb a;
    public boolean a0;
    public int b;
    public boolean b0;
    public final Paint c;
    public Drawable c0;
    public final tn d;
    public float d0;
    public final tn e;
    public boolean e0;
    public final tn f;
    public ValueAnimator f0;
    public sj2 g0;
    public float h;
    public int h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public int l0;
    public final tm n;
    public final View r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public a61(rtb rtbVar, Context context, boolean z) {
        super(context);
        this.b = 8;
        j63 j63Var = j63.h;
        this.n = new tm(350L, j63Var);
        this.G = -1;
        this.I = true;
        this.J = 0;
        this.L = 0.0f;
        this.Q = 0.0f;
        this.U = 1.0f;
        this.d0 = 1.0f;
        this.e0 = true;
        this.h0 = ds7.d4;
        this.s = z;
        this.a = rtbVar;
        d5f.b(this, 0.02f, 1.2f);
        View view = new View(context);
        this.r = view;
        addView(view, sye.c(-1.0f, -1));
        if (z) {
            int M = ol.M(8.0f);
            int i = wtb.Fi;
            int v0 = wtb.v0(i, rtbVar);
            this.E = v0;
            ShapeDrawable b0 = wtb.b0(M, v0);
            qub M2 = uub.M(i);
            setBackground(b0);
            uub.j(this, b0, M2, null, rtbVar);
        }
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(wtb.v0(wtb.Ji, rtbVar));
        tn tnVar = new tn(true, true, false, false, true);
        this.d = tnVar;
        tnVar.n(0.3f, 250L, j63Var);
        tnVar.setCallback(this);
        tnVar.w(ol.M(14.0f));
        if (z) {
            tnVar.x(ol.o());
        }
        tnVar.b = 1;
        tn tnVar2 = new tn(j(), true, false);
        this.e = tnVar2;
        tnVar2.n(0.3f, 250L, j63Var);
        tnVar2.setCallback(this);
        tnVar2.w(ol.M(12.0f));
        tnVar2.b = 1;
        tn tnVar3 = new tn(false, false, true);
        this.f = tnVar3;
        tnVar3.n(0.3f, 250L, j63Var);
        tnVar3.setCallback(this);
        tnVar3.w(ol.M(12.0f));
        tnVar3.x(ol.o());
        tnVar3.t("", true, true);
        tnVar3.b = 1;
        setWillNotDraw(false);
        updateColors();
    }

    private int getWrapWidth() {
        return getPaddingRight() + getPaddingLeft() + ((int) (b(this.f.c() + ol.M(15.66f), this.n.e(false, this.h)) + this.d.c() + (this.b0 ? ol.M(12.0f) : 0.0f)));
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
                view.setBackground(wtb.Y(i, i2, i2));
            }
        }
    }

    @Override // je6
    public final boolean a() {
        return this.R;
    }

    public float b(float f, float f2) {
        return f * f2;
    }

    public final void c(int i, boolean z) {
        tn tnVar = this.f;
        if (z) {
            tnVar.a();
            int i2 = this.W;
            if (i != i2 && i > 0 && i2 > 0) {
                ValueAnimator valueAnimator = this.V;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.V = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.V = ofFloat;
                ofFloat.addUpdateListener(new y51(this, (byte) 0));
                this.V.addListener(new z51(this, (byte) 1));
                z00.o(2.0f, this.V);
                this.V.setDuration(200L);
                this.V.start();
            }
        }
        this.W = i;
        this.h = (i != 0 || this.a0) ? 1.0f : 0.0f;
        tnVar.t(of6.E(i, ' '), z, true);
        invalidate();
    }

    public final void d() {
        ShapeDrawable b0 = wtb.b0(ol.M(this.b), this.E);
        if (this.y) {
            setBackground(b0);
            return;
        }
        qub M = uub.M(this.x ? wtb.ob : wtb.Fi);
        rtb rtbVar = this.a;
        setBackground(b0);
        uub.j(this, b0, M, null, rtbVar);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.x = true;
        setFilled(true);
        if (!this.y) {
            this.E = wtb.v0(wtb.ob, this.a);
            d();
        }
        updateColors();
    }

    public final void f() {
        setRoundRadius(24);
    }

    public final void g(CharSequence charSequence, boolean z) {
        boolean z2 = charSequence != null;
        tn tnVar = this.e;
        if (z) {
            tnVar.a();
        }
        setContentDescription(charSequence);
        invalidate();
        if (!this.N || z2) {
            tnVar.t(charSequence, z, true);
        } else {
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.M = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, 0.0f);
            this.M = ofFloat;
            ofFloat.addUpdateListener(new y51(this, (byte) 3));
            this.M.addListener(new z51(this, (byte) 0));
            this.M.setDuration(200L);
            this.M.setInterpolator(j63.f);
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
        ofFloat2.addUpdateListener(new y51(this, (byte) 4));
        this.M.setDuration(200L);
        this.M.setInterpolator(j63.f);
        this.M.start();
    }

    public TextPaint getTextPaint() {
        return this.d.a;
    }

    public final void h(CharSequence charSequence, boolean z) {
        i(charSequence, false, true);
    }

    public final void i(CharSequence charSequence, boolean z, boolean z2) {
        tn tnVar = this.d;
        if (z) {
            tnVar.a();
        }
        tnVar.t(charSequence, z, z2);
        setContentDescription(charSequence);
        invalidate();
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.e0;
    }

    public boolean j() {
        return !(this instanceof yj1);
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
            ue6 ue6Var = this.O;
            if (z2) {
                if (ue6Var == null) {
                    ue6 ue6Var2 = new ue6(this.a);
                    this.O = ue6Var2;
                    ue6Var2.setCallback(this);
                    ue6 ue6Var3 = this.O;
                    ue6Var3.t = 2.0f;
                    ue6Var3.D = true;
                    ue6Var3.x.setStrokeWidth(0.0f);
                    this.O.f(wtb.p1(0.02f, -1), wtb.p1(0.375f, -1));
                }
                ue6 ue6Var4 = this.O;
                ue6Var4.c = -1L;
                ue6Var4.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.O.j(this.b);
                this.O.draw(canvas);
            } else if (ue6Var != null) {
                ue6Var.a();
                this.O.draw(canvas);
                if (this.O.c()) {
                    this.O.b = -1L;
                }
            }
        }
        float f2 = this.Q;
        tn tnVar = this.d;
        if (f2 > 0.0f) {
            sj2 sj2Var = this.g0;
            if (sj2Var == null) {
                sj2Var = new sj2(tnVar.a.getColor());
                this.g0 = sj2Var;
            }
            if (this.T) {
                sj2Var.setBounds(0, 0, getWidth(), getHeight());
                this.g0.setAlpha((int) (this.Q * 255.0f));
                float S1 = ol.S1(0.6f, 1.0f, this.Q);
                canvas.save();
                canvas.scale(S1, S1, getWidth() / 2.0f, getHeight() / 2.0f);
                this.g0.draw(canvas);
                canvas.restore();
            } else {
                int M = (int) ((1.0f - this.Q) * ol.M(24.0f));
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
                    canvas.translate(0.0f, (int) (f4 * ol.M(-24.0f)));
                    canvas.scale(1.0f, 1.0f - (this.Q * 0.4f));
                }
                z = true;
            } else {
                z = false;
            }
            float c = tnVar.c();
            float e = this.n.e(false, this.h);
            float M2 = this.b0 ? ol.M(12.0f) : 0.0f;
            float M3 = ol.M(15.66f);
            tn tnVar2 = this.f;
            float b = b(tnVar2.c() + M3, e) + c + M2;
            Rect rect = ol.Q;
            rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - tnVar.e) / 2.0f) - ol.M(1.0f)), (int) ig4.e(getMeasuredWidth() - b, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + tnVar.e) / 2.0f) - ol.M(1.0f)));
            rect.offset(0, (int) ((-ol.M(7.0f)) * this.L));
            tnVar.C = (int) (ol.S1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * this.h0);
            tnVar.setBounds(rect);
            tnVar.draw(canvas);
            if (this.N) {
                tn tnVar3 = this.e;
                b = tnVar3.c();
                rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - tnVar3.e) / 2.0f) - ol.M(1.0f)), (int) ig4.e(getMeasuredWidth() - b, getWidth(), 2.0f, b), (int) (((getMeasuredHeight() + tnVar3.e) / 2.0f) - ol.M(1.0f)));
                rect.offset(0, ol.M(11.0f));
                canvas.save();
                float S12 = ol.S1(0.1f, 1.0f, this.L);
                canvas.scale(S12, S12, rect.centerX(), rect.bottom);
                tnVar3.C = (int) (ol.S1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * 200.0f * this.L);
                tnVar3.setBounds(rect);
                tnVar3.draw(canvas);
                canvas.restore();
            }
            rect.set((int) (cq1.z(getMeasuredWidth(), b, 2.0f, c) + ol.M(this.I ? 5.0f : 2.0f)), (int) ((getMeasuredHeight() - ol.M(18.0f)) / 2.0f), (int) (Math.max(ol.M(9.0f), tnVar2.c() + M2) + cq1.z(getMeasuredWidth(), b, 2.0f, c) + ol.M((this.I ? 5 : 2) + 8)), (int) ((ol.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = ol.P;
            rectF.set(rect);
            if (this.U != 1.0f) {
                canvas.save();
                float f6 = this.U;
                canvas.scale(f6, f6, rect.centerX(), rect.centerY());
            }
            if (this.I) {
                f = 0.5f;
                int S13 = (int) (ol.S1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * this.h0 * e * e);
                Paint paint = this.c;
                paint.setAlpha(S13);
                float M4 = ol.M(this.b0 ? 4.0f : 10.0f);
                canvas.drawRoundRect(rectF, M4, M4, paint);
            } else {
                f = 0.5f;
            }
            CharSequence charSequence = tnVar2.i;
            rect.offset(-ol.M((charSequence != null ? charSequence.length() : 0) > 1 ? 0.3f : 0.0f), -ol.M(0.4f));
            float z4 = ig4.z(1.0f, this.Q, this.h0, e);
            if (this.I) {
                f = 1.0f;
            }
            tnVar2.C = (int) (z4 * f);
            tnVar2.setBounds(rect);
            canvas.save();
            if (this.I && this.b0) {
                this.c0.setAlpha((int) ((1.0f - this.Q) * this.h0 * e * 1.0f));
                this.c0.setBounds(ol.M(1.0f) + rect.left, ol.M(2.0f) + rect.top, this.c0.getIntrinsicWidth() + ol.M(1.0f) + rect.left, this.c0.getIntrinsicHeight() + ol.M(2.0f) + rect.top);
                this.c0.draw(canvas);
                canvas.translate(M2 / 2.0f, 0.0f);
            }
            tnVar2.draw(canvas);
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
            int M = ol.M(this.b);
            this.E = i;
            setBackground(wtb.b0(M, i));
            return;
        }
        this.F = true;
        this.d.u(i);
        int p1 = wtb.p1(0.1f, i);
        int i2 = this.b;
        this.r.setBackground(wtb.Y(p1, i2, i2));
    }

    public void setCountFilled(boolean z) {
        this.I = z;
        float M = ol.M(z ? 12.0f : 14.0f);
        tn tnVar = this.f;
        tnVar.w(M);
        tnVar.u(this.I ? this.E : this.d.a.getColor());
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
            ofFloat.addUpdateListener(new y51(this, (byte) 1));
            this.f0.start();
        }
        super.setEnabled(z);
    }

    public void setFilled(boolean z) {
        if (this.s == z) {
            return;
        }
        this.s = z;
        tn tnVar = this.d;
        if (z) {
            d();
            tnVar.x(ol.o());
        } else {
            setBackground(null);
            tnVar.x(null);
        }
        updateColors();
    }

    public void setFlickeringLoading(boolean z) {
        this.P = z;
    }

    public void setGlobalAlpha(float f) {
        this.h0 = (int) (f * 255.0f);
    }

    @Override // je6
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
            ofFloat.addUpdateListener(new y51(this, (byte) 2));
            this.S.addListener(new y7((byte) 10, (Object) this, z));
            this.S.setDuration(this.T ? 240L : 320L);
            this.S.setInterpolator(j63.h);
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
        tn tnVar = this.d;
        tnVar.u(i);
        if (this.s) {
            return;
        }
        setRippleColor(wtb.p1(0.1f, tnVar.a.getColor()));
    }

    public void setTextColorKey(int i) {
        this.G = i;
        this.F = false;
        updateColors();
    }

    public void setUseWrapContent(boolean z) {
        this.w = z;
    }

    @Override // otb
    public void updateColors() {
        if (!this.y) {
            this.E = wtb.v0(this.x ? wtb.ob : wtb.Fi, this.a);
        }
        boolean z = this.F;
        tn tnVar = this.d;
        if (!z) {
            int i = this.G;
            if (i < 0) {
                i = this.s ? this.x ? wtb.pb : wtb.Ji : wtb.Fi;
            }
            tnVar.u(wtb.v0(i, this.a));
        }
        if (this.s) {
            setRippleColor(wtb.v0(wtb.i6, this.a));
        } else if (!this.F) {
            setRippleColor(wtb.p1(0.1f, tnVar.a.getColor()));
        }
        if (!this.F) {
            this.e.u(wtb.v0(this.s ? this.x ? wtb.pb : wtb.Ji : wtb.Fi, this.a));
        }
        this.f.u(this.E);
        this.c.setColor(wtb.v0(wtb.Ji, this.a));
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.O == drawable || this.d == drawable || this.e == drawable || this.f == drawable || super.verifyDrawable(drawable);
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }

    public a61(Context context, rtb rtbVar) {
        this(rtbVar, context, true);
    }
}
