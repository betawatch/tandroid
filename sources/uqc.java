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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uqc extends i6b {
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public ValueAnimator e0;
    public float f0;
    public final float[] g0;
    public boolean h0;
    public final /* synthetic */ vqc i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uqc(vqc vqcVar, Context context) {
        super(context, null);
        this.i0 = vqcVar;
        this.a0 = new Paint(1);
        this.b0 = false;
        this.c0 = false;
        this.d0 = false;
        this.f0 = 0.0f;
        this.g0 = new float[8];
        setWillNotDraw(false);
        int i = vqcVar.v0;
        setPadding(i, 0, i, 0);
        setDelegate(new tqc(this));
    }

    public final float R() {
        vqc vqcVar = this.i0;
        return Math.min(1.0f, Math.max(0.0f, vqcVar.n1 / (vqcVar.k1 * 2.0f)));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        vqc vqcVar = this.i0;
        jrc jrcVar = vqcVar.m1;
        int i = vqcVar.k1;
        GradientDrawable gradientDrawable = vqcVar.l1;
        float R = R();
        boolean z = R == 0.0f && !vqcVar.L;
        if (this.d0 != z) {
            ValueAnimator valueAnimator = this.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.d0 = z;
            ValueAnimator valueAnimator2 = this.e0;
            float f = this.f0;
            if (valueAnimator2 == null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                this.e0 = ofFloat;
                ofFloat.addUpdateListener(new usb(this, (byte) 17));
                this.e0.setDuration(200L);
            } else {
                valueAnimator2.setFloatValues(f, z ? 1.0f : 0.0f);
            }
            this.e0.start();
        }
        boolean z2 = this.f0 > 0.5f;
        if (this.h0 != z2) {
            this.h0 = z2;
            boolean z3 = cn.B(l8c.u0(l8c.b5, vqcVar.K0)) > 0.721f;
            boolean z4 = cn.B(l8c.s(l8c.u0(l8c.m8, vqcVar.K0), 855638016)) > 0.721f;
            if (!z2) {
                z3 = z4;
            }
            cn.r3(vqcVar.getWindow(), z3);
        }
        if (this.f0 > 0.0f) {
            int u0 = l8c.u0(l8c.b5, vqcVar.K0);
            Paint paint = this.a0;
            paint.setColor(u0);
            float max = (int) Math.max(0.0f, jrcVar.getTranslationY() + (cn.m - i) + ((1.0f - R()) * i) + vqcVar.n1 + cn.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(vqcVar.v0, cn.Y1(this.f0, r1, -cn.m), getMeasuredWidth() - vqcVar.v0, max, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (jrcVar.getTranslationY() + cn.m) - i);
        int M = cn.M(36.0f);
        int M2 = cn.M(4.0f);
        int i2 = (int) ((1.0f - R) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(cn.M(2.0f));
        gradientDrawable.setColor(or2.p(l8c.u0(l8c.rj, vqcVar.K0), (int) (Color.alpha(r5) * R)));
        gradientDrawable.setBounds((getWidth() - M) / 2, dg9.w(10.0f, vqcVar.n1, i2), (getWidth() + M) / 2, cn.M(10.0f) + vqcVar.n1 + i2 + M2);
        gradientDrawable.draw(canvas2);
        canvas2.restore();
    }

    @Override // android.view.View
    public final float getTranslationY() {
        return this.i0.m1.getTranslationY();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        cn.h3(new bpc(this, (byte) 3), 200L);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        vqc vqcVar = this.i0;
        GradientDrawable gradientDrawable = vqcVar.l1;
        jrc jrcVar = vqcVar.m1;
        if (jrcVar.c()) {
            vqcVar.n1 = jrcVar.getContentTopOffset();
            vqcVar.b.invalidate();
        }
        super.onDraw(canvas);
        float R = R();
        int i = vqcVar.k1;
        int i2 = (int) ((1.0f - R) * i);
        int i3 = cn.m - i;
        canvas.save();
        canvas.translate(0.0f, jrcVar.getTranslationY() + i3);
        vqcVar.t0.setBounds(0, (vqcVar.n1 - vqcVar.u0) + i2, getMeasuredWidth(), getMeasuredHeight() + (i3 < 0 ? -i3 : 0));
        vqcVar.t0.draw(canvas);
        if (R > 0.0f && R < 1.0f) {
            float M = cn.M(12.0f) * R;
            gradientDrawable.setColor(l8c.u0(l8c.b5, vqcVar.K0));
            float[] fArr = this.g0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(vqcVar.v0, vqcVar.n1 + i2, getWidth() - vqcVar.v0, cn.M(24.0f) + vqcVar.n1 + i2);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            vqc vqcVar = this.i0;
            if (vqcVar.n1 != 0 && motionEvent.getY() < vqcVar.n1) {
                vqcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // i6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = cn.m;
        int size = View.MeasureSpec.getSize(getMeasuredHeight()) - i5;
        int J = J();
        int i6 = (int) ((size + J) * 0.2f);
        this.c0 = true;
        int M = cn.M(20.0f);
        vqc vqcVar = this.i0;
        jrc jrcVar = vqcVar.m1;
        if (J > M) {
            jrcVar.a(true);
            vqcVar.s0 = false;
            this.b0 = true;
        } else {
            jrcVar.a(false);
            vqcVar.s0 = true;
            this.b0 = false;
        }
        jrcVar.setContentViewPaddingTop(i6);
        if (getPaddingTop() != i5) {
            int i7 = vqcVar.v0;
            setPadding(i7, i5, i7, 0);
        }
        this.c0 = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.i0.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        this.i0.m1.setTranslationY(f);
        invalidate();
    }
}
