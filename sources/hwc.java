// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class hwc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ jwc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwc(jwc jwcVar, Context context) {
        super(context);
        this.e = jwcVar;
        this.c = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        jwc jwcVar = this.e;
        Drawable drawable = jwcVar.p1;
        RectF rectF = jwcVar.v1;
        int M = cn.M(6.0f) + (jwcVar.w1 - jwcVar.u0);
        int M2 = (jwcVar.w1 - jwcVar.u0) - cn.M(13.0f);
        int M3 = cn.M(50.0f) + getMeasuredHeight();
        int i = jwcVar.u0;
        int i2 = cn.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        int i5 = (M3 + i) - i2;
        float translationY = getTranslationY() + i + i3;
        int i6 = cn.m;
        if (translationY < (i6 << 1)) {
            int min = (int) Math.min(i6, ((r8 - i3) - jwcVar.u0) - getTranslationY());
            i3 -= min;
            i5 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / cn.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + jwcVar.u0 + i3;
        float f2 = cn.m;
        int min2 = translationY2 < f2 ? (int) Math.min(f2, ((r7 - i3) - jwcVar.u0) - getTranslationY()) : 0;
        drawable.setBounds(0, i3, getMeasuredWidth(), i5);
        drawable.draw(canvas);
        if (!jwcVar.L1) {
            if (f != 1.0f) {
                d7c.q0.setColor(jwcVar.y1);
                rectF.set(jwcVar.v0, jwcVar.u0 + i3, getMeasuredWidth() - jwcVar.v0, cn.M(24.0f) + jwcVar.u0 + i3);
                canvas.drawRoundRect(rectF, cn.M(12.0f) * f, cn.M(12.0f) * f, d7c.q0);
            }
            int M4 = cn.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i4, (getMeasuredWidth() + M4) / 2, cn.M(4.0f) + i4);
            d7c.q0.setColor(d7c.v0(null, jwcVar.B1, false));
            canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), d7c.q0);
        }
        if (min2 > 0) {
            d7c.q0.setColor(jwcVar.y1);
        }
        boolean z = min2 > cn.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = cn.B(d7c.u0(d7c.b5, jwcVar.K0)) > 0.721f;
            boolean z3 = cn.B(d7c.s(d7c.u0(d7c.m8, jwcVar.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            cn.r3(jwcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            jwc jwcVar = this.e;
            if (y < jwcVar.w1) {
                jwcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.H0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i2);
        this.c = true;
        jwc jwcVar = this.e;
        bda bdaVar = jwcVar.m1;
        int i3 = jwcVar.v0;
        setPadding(i3, cn.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (jwcVar.d) {
            M = cn.M(8.0f);
            jwcVar.n0(false);
            int i4 = jwcVar.w1;
            if (i4 != 0) {
                float f = i4;
                this.b = f;
                setTranslationY(f);
                ValueAnimator valueAnimator = this.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b, 0.0f);
                this.a = ofFloat;
                ofFloat.addUpdateListener(new grb(this, (byte) 21));
                this.a.setDuration(250L);
                this.a.setInterpolator(kb.w);
                this.a.addListener(new rhb(this, (byte) 24));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + cn.M(8.0f);
            jwcVar.s0 = true;
        }
        if (bdaVar.getPaddingTop() != M) {
            this.c = true;
            bdaVar.setPadding(0, M, 0, 0);
            this.c = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        invalidate();
    }
}
