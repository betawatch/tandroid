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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gdc extends kua {
    public final Paint T;
    public boolean U;
    public boolean V;
    public boolean W;
    public ValueAnimator a0;
    public float b0;
    public final float[] c0;
    public boolean d0;
    public final /* synthetic */ hdc e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gdc(hdc hdcVar, Context context) {
        super(context, null);
        this.e0 = hdcVar;
        this.T = new Paint(1);
        this.U = false;
        this.V = false;
        this.W = false;
        this.b0 = 0.0f;
        this.c0 = new float[8];
        setWillNotDraw(false);
        int i = hdcVar.s0;
        setPadding(i, 0, i, 0);
        setDelegate(new fdc(this));
    }

    public final float R() {
        hdc hdcVar = this.e0;
        return Math.min(1.0f, Math.max(0.0f, hdcVar.k1 / (hdcVar.h1 * 2.0f)));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        hdc hdcVar = this.e0;
        vdc vdcVar = hdcVar.j1;
        int i = hdcVar.h1;
        GradientDrawable gradientDrawable = hdcVar.i1;
        float R = R();
        boolean z = R == 0.0f && !hdcVar.I;
        if (this.W != z) {
            ValueAnimator valueAnimator = this.a0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.W = z;
            ValueAnimator valueAnimator2 = this.a0;
            float f = this.b0;
            if (valueAnimator2 == null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                this.a0 = ofFloat;
                ofFloat.addUpdateListener(new dxb(this, (byte) 11));
                this.a0.setDuration(200L);
            } else {
                valueAnimator2.setFloatValues(f, z ? 1.0f : 0.0f);
            }
            this.a0.start();
        }
        boolean z2 = this.b0 > 0.5f;
        if (this.d0 != z2) {
            this.d0 = z2;
            boolean z3 = ul.B(svb.w0(svb.h5, hdcVar.H0)) > 0.721f;
            boolean z4 = ul.B(svb.v(svb.w0(svb.s8, hdcVar.H0), 855638016)) > 0.721f;
            if (!z2) {
                z3 = z4;
            }
            ul.p3(hdcVar.getWindow(), z3);
        }
        if (this.b0 > 0.0f) {
            int w0 = svb.w0(svb.h5, hdcVar.H0);
            Paint paint = this.T;
            paint.setColor(w0);
            float max = (int) Math.max(0.0f, vdcVar.getTranslationY() + (ul.m - i) + ((1.0f - R()) * i) + hdcVar.k1 + ul.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(hdcVar.s0, ul.W1(this.b0, r1, -ul.m), getMeasuredWidth() - hdcVar.s0, max, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (vdcVar.getTranslationY() + ul.m) - i);
        int M = ul.M(36.0f);
        int M2 = ul.M(4.0f);
        int i2 = (int) ((1.0f - R) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(ul.M(2.0f));
        gradientDrawable.setColor(qo2.o(svb.w0(svb.xj, hdcVar.H0), (int) (Color.alpha(r5) * R)));
        gradientDrawable.setBounds((getWidth() - M) / 2, to9.w(10.0f, hdcVar.k1, i2), (getWidth() + M) / 2, ul.M(10.0f) + hdcVar.k1 + i2 + M2);
        gradientDrawable.draw(canvas2);
        canvas2.restore();
    }

    @Override // android.view.View
    public final float getTranslationY() {
        return this.e0.j1.getTranslationY();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ul.f3(new wub(this, (byte) 16), 200L);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        hdc hdcVar = this.e0;
        GradientDrawable gradientDrawable = hdcVar.i1;
        vdc vdcVar = hdcVar.j1;
        if (vdcVar.c()) {
            hdcVar.k1 = vdcVar.getContentTopOffset();
            hdcVar.b.invalidate();
        }
        super.onDraw(canvas);
        float R = R();
        int i = hdcVar.h1;
        int i2 = (int) ((1.0f - R) * i);
        int i3 = ul.m - i;
        canvas.save();
        canvas.translate(0.0f, vdcVar.getTranslationY() + i3);
        hdcVar.q0.setBounds(0, (hdcVar.k1 - hdcVar.r0) + i2, getMeasuredWidth(), getMeasuredHeight() + (i3 < 0 ? -i3 : 0));
        hdcVar.q0.draw(canvas);
        if (R > 0.0f && R < 1.0f) {
            float M = ul.M(12.0f) * R;
            gradientDrawable.setColor(svb.w0(svb.h5, hdcVar.H0));
            float[] fArr = this.c0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(hdcVar.s0, hdcVar.k1 + i2, getWidth() - hdcVar.s0, ul.M(24.0f) + hdcVar.k1 + i2);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            hdc hdcVar = this.e0;
            if (hdcVar.k1 != 0 && motionEvent.getY() < hdcVar.k1) {
                hdcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // kua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = ul.m;
        int size = View.MeasureSpec.getSize(getMeasuredHeight()) - i5;
        int J = J();
        int i6 = (int) ((size + J) * 0.2f);
        this.V = true;
        int M = ul.M(20.0f);
        hdc hdcVar = this.e0;
        vdc vdcVar = hdcVar.j1;
        if (J > M) {
            vdcVar.a(true);
            hdcVar.p0 = false;
            this.U = true;
        } else {
            vdcVar.a(false);
            hdcVar.p0 = true;
            this.U = false;
        }
        vdcVar.setContentViewPaddingTop(i6);
        if (getPaddingTop() != i5) {
            int i7 = hdcVar.s0;
            setPadding(i7, i5, i7, 0);
        }
        this.V = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.V) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        this.e0.j1.setTranslationY(f);
        invalidate();
    }
}
