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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class l61 extends FrameLayout implements fg6, fwb {
    public int E;
    public boolean F;
    public int G;
    public int H;
    public boolean I;
    public int J;
    public i41 K;
    public float L;
    public ValueAnimator M;
    public boolean N;
    public qg6 O;
    public boolean P;
    public float Q;
    public boolean R;
    public ValueAnimator S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public int W;
    public iwb a;
    public boolean a0;
    public int b;
    public boolean b0;
    public final Paint c;
    public Drawable c0;
    public final ho d;
    public float d0;
    public final ho e;
    public boolean e0;
    public final ho f;
    public ValueAnimator f0;
    public bk2 g0;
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

    public l61(iwb iwbVar, Context context, boolean z) {
        super(context);
        this.b = 8;
        t63 t63Var = t63.h;
        this.n = new gn(350L, t63Var);
        this.G = -1;
        this.I = true;
        this.J = 0;
        this.L = 0.0f;
        this.Q = 0.0f;
        this.U = 1.0f;
        this.d0 = 1.0f;
        this.e0 = true;
        this.h0 = dv7.d4;
        this.s = z;
        this.a = iwbVar;
        w7f.b(this, 0.02f, 1.2f);
        View view = new View(context);
        this.r = view;
        addView(view, k1f.c(-1.0f, -1));
        if (z) {
            int M = bm.M(8.0f);
            int i = nwb.Di;
            int w0 = nwb.w0(i, iwbVar);
            this.E = w0;
            ShapeDrawable b0 = nwb.b0(M, w0);
            hxb M2 = lxb.M(i);
            setBackground(b0);
            lxb.j(this, b0, M2, null, iwbVar);
        }
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(nwb.w0(nwb.Hi, iwbVar));
        ho hoVar = new ho(true, true, false, false, true);
        this.d = hoVar;
        hoVar.n(0.3f, 250L, t63Var);
        hoVar.setCallback(this);
        hoVar.w(bm.M(14.0f));
        if (z) {
            hoVar.x(bm.o());
        }
        hoVar.b = 1;
        ho hoVar2 = new ho(j(), true, false);
        this.e = hoVar2;
        hoVar2.n(0.3f, 250L, t63Var);
        hoVar2.setCallback(this);
        hoVar2.w(bm.M(12.0f));
        hoVar2.b = 1;
        ho hoVar3 = new ho(false, false, true);
        this.f = hoVar3;
        hoVar3.n(0.3f, 250L, t63Var);
        hoVar3.setCallback(this);
        hoVar3.w(bm.M(12.0f));
        hoVar3.x(bm.o());
        hoVar3.t("", true, true);
        hoVar3.b = 1;
        setWillNotDraw(false);
        updateColors();
    }

    private int getWrapWidth() {
        return getPaddingRight() + getPaddingLeft() + ((int) (b(this.f.c() + bm.M(15.66f), this.n.e(false, this.h)) + this.d.c() + (this.b0 ? bm.M(12.0f) : 0.0f)));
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
                view.setBackground(nwb.Y(i, i2, i2));
            }
        }
    }

    @Override // fg6
    public final boolean a() {
        return this.R;
    }

    public float b(float f, float f2) {
        return f * f2;
    }

    public final void c(int i, boolean z) {
        ho hoVar = this.f;
        if (z) {
            hoVar.a();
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
                this.V.addListener(new k61(this, (byte) 1));
                k10.o(2.0f, this.V);
                this.V.setDuration(200L);
                this.V.start();
            }
        }
        this.W = i;
        this.h = (i != 0 || this.a0) ? 1.0f : 0.0f;
        hoVar.t(kh6.E(i, ' '), z, true);
        invalidate();
    }

    public final void d() {
        ShapeDrawable b0 = nwb.b0(bm.M(this.b), this.E);
        if (this.y) {
            setBackground(b0);
            return;
        }
        hxb M = lxb.M(this.x ? nwb.ob : nwb.Di);
        iwb iwbVar = this.a;
        setBackground(b0);
        lxb.j(this, b0, M, null, iwbVar);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.x = true;
        setFilled(true);
        if (!this.y) {
            this.E = nwb.w0(nwb.ob, this.a);
            d();
        }
        updateColors();
    }

    public final void f() {
        setRoundRadius(24);
    }

    public final void g(CharSequence charSequence, boolean z) {
        boolean z2 = charSequence != null;
        ho hoVar = this.e;
        if (z) {
            hoVar.a();
        }
        setContentDescription(charSequence);
        invalidate();
        if (!this.N || z2) {
            hoVar.t(charSequence, z, true);
        } else {
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.M = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, 0.0f);
            this.M = ofFloat;
            ofFloat.addUpdateListener(new j61(this, (byte) 3));
            this.M.addListener(new k61(this, (byte) 0));
            this.M.setDuration(200L);
            this.M.setInterpolator(t63.f);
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
        this.M.setInterpolator(t63.f);
        this.M.start();
    }

    public TextPaint getTextPaint() {
        return this.d.a;
    }

    public final void h(CharSequence charSequence, boolean z) {
        i(charSequence, false, true);
    }

    public final void i(CharSequence charSequence, boolean z, boolean z2) {
        ho hoVar = this.d;
        if (z) {
            hoVar.a();
        }
        hoVar.t(charSequence, z, z2);
        setContentDescription(charSequence);
        invalidate();
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.e0;
    }

    public boolean j() {
        return !(this instanceof kk1);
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
            qg6 qg6Var = this.O;
            if (z2) {
                if (qg6Var == null) {
                    qg6 qg6Var2 = new qg6(this.a);
                    this.O = qg6Var2;
                    qg6Var2.setCallback(this);
                    qg6 qg6Var3 = this.O;
                    qg6Var3.t = 2.0f;
                    qg6Var3.D = true;
                    qg6Var3.x.setStrokeWidth(0.0f);
                    this.O.f(nwb.r1(0.02f, -1), nwb.r1(0.375f, -1));
                }
                qg6 qg6Var4 = this.O;
                qg6Var4.c = -1L;
                qg6Var4.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.O.j(this.b);
                this.O.draw(canvas);
            } else if (qg6Var != null) {
                qg6Var.a();
                this.O.draw(canvas);
                if (this.O.c()) {
                    this.O.b = -1L;
                }
            }
        }
        float f2 = this.Q;
        ho hoVar = this.d;
        if (f2 > 0.0f) {
            bk2 bk2Var = this.g0;
            if (bk2Var == null) {
                bk2Var = new bk2(hoVar.a.getColor());
                this.g0 = bk2Var;
            }
            if (this.T) {
                bk2Var.setBounds(0, 0, getWidth(), getHeight());
                this.g0.setAlpha((int) (this.Q * 255.0f));
                float U1 = bm.U1(0.6f, 1.0f, this.Q);
                canvas.save();
                canvas.scale(U1, U1, getWidth() / 2.0f, getHeight() / 2.0f);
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
            float c = hoVar.c();
            float e = this.n.e(false, this.h);
            float M2 = this.b0 ? bm.M(12.0f) : 0.0f;
            float M3 = bm.M(15.66f);
            ho hoVar2 = this.f;
            float b = b(hoVar2.c() + M3, e) + c + M2;
            Rect rect = bm.Q;
            rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - hoVar.e) / 2.0f) - bm.M(1.0f)), (int) bh4.e(getMeasuredWidth() - b, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + hoVar.e) / 2.0f) - bm.M(1.0f)));
            rect.offset(0, (int) ((-bm.M(7.0f)) * this.L));
            hoVar.C = (int) (bm.U1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * this.h0);
            hoVar.setBounds(rect);
            hoVar.draw(canvas);
            if (this.N) {
                ho hoVar3 = this.e;
                b = hoVar3.c();
                rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - hoVar3.e) / 2.0f) - bm.M(1.0f)), (int) bh4.e(getMeasuredWidth() - b, getWidth(), 2.0f, b), (int) (((getMeasuredHeight() + hoVar3.e) / 2.0f) - bm.M(1.0f)));
                rect.offset(0, bm.M(11.0f));
                canvas.save();
                float U12 = bm.U1(0.1f, 1.0f, this.L);
                canvas.scale(U12, U12, rect.centerX(), rect.bottom);
                hoVar3.C = (int) (bm.U1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * 200.0f * this.L);
                hoVar3.setBounds(rect);
                hoVar3.draw(canvas);
                canvas.restore();
            }
            rect.set((int) (nq1.y(getMeasuredWidth(), b, 2.0f, c) + bm.M(this.I ? 5.0f : 2.0f)), (int) ((getMeasuredHeight() - bm.M(18.0f)) / 2.0f), (int) (Math.max(bm.M(9.0f), hoVar2.c() + M2) + nq1.y(getMeasuredWidth(), b, 2.0f, c) + bm.M((this.I ? 5 : 2) + 8)), (int) ((bm.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = bm.P;
            rectF.set(rect);
            if (this.U != 1.0f) {
                canvas.save();
                float f6 = this.U;
                canvas.scale(f6, f6, rect.centerX(), rect.centerY());
            }
            if (this.I) {
                f = 0.5f;
                int U13 = (int) (bm.U1(0.5f, 1.0f, this.d0) * (1.0f - this.Q) * this.h0 * e * e);
                Paint paint = this.c;
                paint.setAlpha(U13);
                float M4 = bm.M(this.b0 ? 4.0f : 10.0f);
                canvas.drawRoundRect(rectF, M4, M4, paint);
            } else {
                f = 0.5f;
            }
            CharSequence charSequence = hoVar2.i;
            rect.offset(-bm.M((charSequence != null ? charSequence.length() : 0) > 1 ? 0.3f : 0.0f), -bm.M(0.4f));
            float z4 = bh4.z(1.0f, this.Q, this.h0, e);
            if (this.I) {
                f = 1.0f;
            }
            hoVar2.C = (int) (z4 * f);
            hoVar2.setBounds(rect);
            canvas.save();
            if (this.I && this.b0) {
                this.c0.setAlpha((int) ((1.0f - this.Q) * this.h0 * e * 1.0f));
                this.c0.setBounds(bm.M(1.0f) + rect.left, bm.M(2.0f) + rect.top, this.c0.getIntrinsicWidth() + bm.M(1.0f) + rect.left, this.c0.getIntrinsicHeight() + bm.M(2.0f) + rect.top);
                this.c0.draw(canvas);
                canvas.translate(M2 / 2.0f, 0.0f);
            }
            hoVar2.draw(canvas);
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
            setBackground(nwb.b0(M, i));
            return;
        }
        this.F = true;
        this.d.u(i);
        int r1 = nwb.r1(0.1f, i);
        int i2 = this.b;
        this.r.setBackground(nwb.Y(r1, i2, i2));
    }

    public void setCountFilled(boolean z) {
        this.I = z;
        float M = bm.M(z ? 12.0f : 14.0f);
        ho hoVar = this.f;
        hoVar.w(M);
        hoVar.u(this.I ? this.E : this.d.a.getColor());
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
        ho hoVar = this.d;
        if (z) {
            d();
            hoVar.x(bm.o());
        } else {
            setBackground(null);
            hoVar.x(null);
        }
        updateColors();
    }

    public void setFlickeringLoading(boolean z) {
        this.P = z;
    }

    public void setGlobalAlpha(float f) {
        this.h0 = (int) (f * 255.0f);
    }

    @Override // fg6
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
            this.S.addListener(new a8((byte) 10, (Object) this, z));
            this.S.setDuration(this.T ? 240L : 320L);
            this.S.setInterpolator(t63.h);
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
        ho hoVar = this.d;
        hoVar.u(i);
        if (this.s) {
            return;
        }
        setRippleColor(nwb.r1(0.1f, hoVar.a.getColor()));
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
            this.E = nwb.w0(this.x ? nwb.ob : nwb.Di, this.a);
        }
        boolean z = this.F;
        ho hoVar = this.d;
        if (!z) {
            int i = this.G;
            if (i < 0) {
                i = this.s ? this.x ? nwb.pb : nwb.Hi : nwb.Di;
            }
            hoVar.u(nwb.w0(i, this.a));
        }
        if (this.s) {
            setRippleColor(nwb.w0(nwb.i6, this.a));
        } else if (!this.F) {
            setRippleColor(nwb.r1(0.1f, hoVar.a.getColor()));
        }
        if (!this.F) {
            this.e.u(nwb.w0(this.s ? this.x ? nwb.pb : nwb.Hi : nwb.Di, this.a));
        }
        this.f.u(this.E);
        this.c.setColor(nwb.w0(nwb.Hi, this.a));
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.O == drawable || this.d == drawable || this.e == drawable || this.f == drawable || super.verifyDrawable(drawable);
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public l61(Context context, iwb iwbVar) {
        this(iwbVar, context, true);
    }
}
