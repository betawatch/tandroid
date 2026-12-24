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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class pxc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ rxc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pxc(rxc rxcVar, Context context) {
        super(context);
        this.e = rxcVar;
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
        rxc rxcVar = this.e;
        Drawable drawable = rxcVar.p1;
        RectF rectF = rxcVar.v1;
        int M = cn.M(6.0f) + (rxcVar.w1 - rxcVar.u0);
        int M2 = (rxcVar.w1 - rxcVar.u0) - cn.M(13.0f);
        int M3 = cn.M(50.0f) + getMeasuredHeight();
        int i = rxcVar.u0;
        int i2 = cn.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        int i5 = (M3 + i) - i2;
        float translationY = getTranslationY() + i + i3;
        int i6 = cn.m;
        if (translationY < (i6 << 1)) {
            int min = (int) Math.min(i6, ((r8 - i3) - rxcVar.u0) - getTranslationY());
            i3 -= min;
            i5 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / cn.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + rxcVar.u0 + i3;
        float f2 = cn.m;
        int min2 = translationY2 < f2 ? (int) Math.min(f2, ((r7 - i3) - rxcVar.u0) - getTranslationY()) : 0;
        drawable.setBounds(0, i3, getMeasuredWidth(), i5);
        drawable.draw(canvas);
        if (!rxcVar.L1) {
            if (f != 1.0f) {
                l8c.q0.setColor(rxcVar.y1);
                rectF.set(rxcVar.v0, rxcVar.u0 + i3, getMeasuredWidth() - rxcVar.v0, cn.M(24.0f) + rxcVar.u0 + i3);
                canvas.drawRoundRect(rectF, cn.M(12.0f) * f, cn.M(12.0f) * f, l8c.q0);
            }
            int M4 = cn.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i4, (getMeasuredWidth() + M4) / 2, cn.M(4.0f) + i4);
            l8c.q0.setColor(l8c.v0(null, rxcVar.B1, false));
            canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), l8c.q0);
        }
        if (min2 > 0) {
            l8c.q0.setColor(rxcVar.y1);
        }
        boolean z = min2 > cn.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = cn.B(l8c.u0(l8c.b5, rxcVar.K0)) > 0.721f;
            boolean z3 = cn.B(l8c.s(l8c.u0(l8c.m8, rxcVar.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            cn.r3(rxcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            rxc rxcVar = this.e;
            if (y < rxcVar.w1) {
                rxcVar.dismiss();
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
        rxc rxcVar = this.e;
        bea beaVar = rxcVar.m1;
        int i3 = rxcVar.v0;
        setPadding(i3, cn.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (rxcVar.d) {
            M = cn.M(8.0f);
            rxcVar.n0(false);
            int i4 = rxcVar.w1;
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
                ofFloat.addUpdateListener(new usb(this, (byte) 20));
                this.a.setDuration(250L);
                this.a.setInterpolator(kb.w);
                this.a.addListener(new qib(this, (byte) 24));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + cn.M(8.0f);
            rxcVar.s0 = true;
        }
        if (beaVar.getPaddingTop() != M) {
            this.c = true;
            beaVar.setPadding(0, M, 0, 0);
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
