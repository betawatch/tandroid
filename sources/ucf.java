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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ucf extends cqa {
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public ValueAnimator e0;
    public float f0;
    public final float[] g0;
    public boolean h0;
    public final /* synthetic */ vcf i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ucf(vcf vcfVar, Context context) {
        super(context, null);
        this.i0 = vcfVar;
        this.a0 = new Paint(1);
        this.b0 = false;
        this.c0 = false;
        this.d0 = false;
        this.f0 = 0.0f;
        this.g0 = new float[8];
        setWillNotDraw(false);
        int i = vcfVar.v0;
        setPadding(i, 0, i, 0);
        setDelegate(new tcf(this));
    }

    public final float R() {
        vcf vcfVar = this.i0;
        return Math.min(1.0f, Math.max(0.0f, vcfVar.n1 / (vcfVar.k1 * 2.0f)));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        vcf vcfVar = this.i0;
        edf edfVar = vcfVar.m1;
        int i = vcfVar.k1;
        GradientDrawable gradientDrawable = vcfVar.l1;
        float R = R();
        boolean z = R == 0.0f && !vcfVar.L;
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
                ofFloat.addUpdateListener(new fbb(this, (byte) 18));
                this.e0.setDuration(200L);
            } else {
                valueAnimator2.setFloatValues(f, z ? 1.0f : 0.0f);
            }
            this.e0.start();
        }
        boolean z2 = this.f0 > 0.5f;
        if (this.h0 != z2) {
            this.h0 = z2;
            boolean z3 = pm.B(ave.u0(ave.b5, vcfVar.K0)) > 0.721f;
            boolean z4 = pm.B(ave.s(ave.u0(ave.m8, vcfVar.K0), 855638016)) > 0.721f;
            if (!z2) {
                z3 = z4;
            }
            pm.s3(vcfVar.getWindow(), z3);
        }
        if (this.f0 > 0.0f) {
            int u0 = ave.u0(ave.b5, vcfVar.K0);
            Paint paint = this.a0;
            paint.setColor(u0);
            float max = (int) Math.max(0.0f, edfVar.getTranslationY() + (pm.m - i) + ((1.0f - R()) * i) + vcfVar.n1 + pm.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(vcfVar.v0, pm.Y1(this.f0, r1, -pm.m), getMeasuredWidth() - vcfVar.v0, max, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (edfVar.getTranslationY() + pm.m) - i);
        int M = pm.M(36.0f);
        int M2 = pm.M(4.0f);
        int i2 = (int) ((1.0f - R) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(pm.M(2.0f));
        gradientDrawable.setColor(en2.p(ave.u0(ave.rj, vcfVar.K0), (int) (Color.alpha(r5) * R)));
        gradientDrawable.setBounds((getWidth() - M) / 2, dd8.v(10.0f, vcfVar.n1, i2), (getWidth() + M) / 2, pm.M(10.0f) + vcfVar.n1 + i2 + M2);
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
        pm.i3(new u8f(this, (byte) 9), 200L);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        vcf vcfVar = this.i0;
        GradientDrawable gradientDrawable = vcfVar.l1;
        edf edfVar = vcfVar.m1;
        if (edfVar.c()) {
            vcfVar.n1 = edfVar.getContentTopOffset();
            vcfVar.b.invalidate();
        }
        super.onDraw(canvas);
        float R = R();
        int i = vcfVar.k1;
        int i2 = (int) ((1.0f - R) * i);
        int i3 = pm.m - i;
        canvas.save();
        canvas.translate(0.0f, edfVar.getTranslationY() + i3);
        vcfVar.t0.setBounds(0, (vcfVar.n1 - vcfVar.u0) + i2, getMeasuredWidth(), getMeasuredHeight() + (i3 < 0 ? -i3 : 0));
        vcfVar.t0.draw(canvas);
        if (R > 0.0f && R < 1.0f) {
            float M = pm.M(12.0f) * R;
            gradientDrawable.setColor(ave.u0(ave.b5, vcfVar.K0));
            float[] fArr = this.g0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(vcfVar.v0, vcfVar.n1 + i2, getWidth() - vcfVar.v0, pm.M(24.0f) + vcfVar.n1 + i2);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            vcf vcfVar = this.i0;
            if (vcfVar.n1 != 0 && motionEvent.getY() < vcfVar.n1) {
                vcfVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // cqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = pm.m;
        int size = View.MeasureSpec.getSize(getMeasuredHeight()) - i5;
        int J = J();
        int i6 = (int) ((size + J) * 0.2f);
        this.c0 = true;
        int M = pm.M(20.0f);
        vcf vcfVar = this.i0;
        edf edfVar = vcfVar.m1;
        if (J > M) {
            edfVar.a(true);
            vcfVar.s0 = false;
            this.b0 = true;
        } else {
            edfVar.a(false);
            vcfVar.s0 = true;
            this.b0 = false;
        }
        edfVar.setContentViewPaddingTop(i6);
        if (getPaddingTop() != i5) {
            int i7 = vcfVar.v0;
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
