// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lbc extends osa {
    public final Paint q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public ValueAnimator u0;
    public float v0;
    public final float[] w0;
    public boolean x0;
    public final /* synthetic */ mbc y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lbc(mbc mbcVar, Context context) {
        super(context, null);
        this.y0 = mbcVar;
        this.q0 = new Paint(1);
        this.r0 = false;
        this.s0 = false;
        this.t0 = false;
        this.v0 = 0.0f;
        this.w0 = new float[8];
        setWillNotDraw(false);
        int i = mbcVar.s0;
        setPadding(i, 0, i, 0);
        setDelegate(new kbc(this));
    }

    public final float Z() {
        mbc mbcVar = this.y0;
        return Math.min(1.0f, Math.max(0.0f, mbcVar.k1 / (mbcVar.h1 * 2.0f)));
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        mbc mbcVar = this.y0;
        acc accVar = mbcVar.j1;
        int i = mbcVar.h1;
        GradientDrawable gradientDrawable = mbcVar.i1;
        float Z = Z();
        boolean z = Z == 0.0f && !mbcVar.I;
        if (this.t0 != z) {
            ValueAnimator valueAnimator = this.u0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.t0 = z;
            ValueAnimator valueAnimator2 = this.u0;
            float f = this.v0;
            if (valueAnimator2 == null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                this.u0 = ofFloat;
                ofFloat.addUpdateListener(new s2c(this, (byte) 7));
                this.u0.setDuration(200L);
            } else {
                valueAnimator2.setFloatValues(f, z ? 1.0f : 0.0f);
            }
            this.u0.start();
        }
        boolean z2 = this.v0 > 0.5f;
        if (this.x0 != z2) {
            this.x0 = z2;
            boolean z3 = ol.B(wtb.v0(wtb.h5, mbcVar.H0)) > 0.721f;
            boolean z4 = ol.B(wtb.v(wtb.v0(wtb.s8, mbcVar.H0), 855638016)) > 0.721f;
            if (!z2) {
                z3 = z4;
            }
            ol.o3(mbcVar.getWindow(), z3);
        }
        if (this.v0 > 0.0f) {
            int v0 = wtb.v0(wtb.h5, mbcVar.H0);
            Paint paint = this.q0;
            paint.setColor(v0);
            float max = (int) Math.max(0.0f, accVar.getTranslationY() + (ol.m - i) + ((1.0f - Z()) * i) + mbcVar.k1 + ol.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(mbcVar.s0, ol.V1(this.v0, r1, -ol.m), getMeasuredWidth() - mbcVar.s0, max, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (accVar.getTranslationY() + ol.m) - i);
        int M = ol.M(36.0f);
        int M2 = ol.M(4.0f);
        int i2 = (int) ((1.0f - Z) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(ol.M(2.0f));
        gradientDrawable.setColor(lo2.o(wtb.v0(wtb.zj, mbcVar.H0), (int) (Color.alpha(r5) * Z)));
        gradientDrawable.setBounds((getWidth() - M) / 2, cn9.w(10.0f, mbcVar.k1, i2), (getWidth() + M) / 2, ol.M(10.0f) + mbcVar.k1 + i2 + M2);
        gradientDrawable.draw(canvas2);
        canvas2.restore();
    }

    @Override // android.view.View
    public final float getTranslationY() {
        return this.y0.j1.getTranslationY();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ol.e3(new cyb(this, (byte) 10), 200L);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        mbc mbcVar = this.y0;
        GradientDrawable gradientDrawable = mbcVar.i1;
        acc accVar = mbcVar.j1;
        if (accVar.c()) {
            mbcVar.k1 = accVar.getContentTopOffset();
            mbcVar.b.invalidate();
        }
        super.onDraw(canvas);
        float Z = Z();
        int i = mbcVar.h1;
        int i2 = (int) ((1.0f - Z) * i);
        int i3 = ol.m - i;
        canvas.save();
        canvas.translate(0.0f, accVar.getTranslationY() + i3);
        mbcVar.q0.setBounds(0, (mbcVar.k1 - mbcVar.r0) + i2, getMeasuredWidth(), getMeasuredHeight() + (i3 < 0 ? -i3 : 0));
        mbcVar.q0.draw(canvas);
        if (Z > 0.0f && Z < 1.0f) {
            float M = ol.M(12.0f) * Z;
            gradientDrawable.setColor(wtb.v0(wtb.h5, mbcVar.H0));
            float[] fArr = this.w0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(mbcVar.s0, mbcVar.k1 + i2, getWidth() - mbcVar.s0, ol.M(24.0f) + mbcVar.k1 + i2);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            mbc mbcVar = this.y0;
            if (mbcVar.k1 != 0 && motionEvent.getY() < mbcVar.k1) {
                mbcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // osa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = ol.m;
        int size = View.MeasureSpec.getSize(getMeasuredHeight()) - i5;
        int R = R();
        int i6 = (int) ((size + R) * 0.2f);
        this.s0 = true;
        int M = ol.M(20.0f);
        mbc mbcVar = this.y0;
        acc accVar = mbcVar.j1;
        if (R > M) {
            accVar.a(true);
            mbcVar.p0 = false;
            this.r0 = true;
        } else {
            accVar.a(false);
            mbcVar.p0 = true;
            this.r0 = false;
        }
        accVar.setContentViewPaddingTop(i6);
        if (getPaddingTop() != i5) {
            int i7 = mbcVar.s0;
            setPadding(i7, i5, i7, 0);
        }
        this.s0 = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.y0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.s0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        this.y0.j1.setTranslationY(f);
        invalidate();
    }
}
