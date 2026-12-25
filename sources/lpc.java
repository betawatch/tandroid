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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lpc extends j5b {
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public ValueAnimator e0;
    public float f0;
    public final float[] g0;
    public boolean h0;
    public final /* synthetic */ mpc i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lpc(mpc mpcVar, Context context) {
        super(context, null);
        this.i0 = mpcVar;
        this.a0 = new Paint(1);
        this.b0 = false;
        this.c0 = false;
        this.d0 = false;
        this.f0 = 0.0f;
        this.g0 = new float[8];
        setWillNotDraw(false);
        int i = mpcVar.v0;
        setPadding(i, 0, i, 0);
        setDelegate(new kpc(this));
    }

    public final float R() {
        mpc mpcVar = this.i0;
        return Math.min(1.0f, Math.max(0.0f, mpcVar.n1 / (mpcVar.k1 * 2.0f)));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        mpc mpcVar = this.i0;
        aqc aqcVar = mpcVar.m1;
        int i = mpcVar.k1;
        GradientDrawable gradientDrawable = mpcVar.l1;
        float R = R();
        boolean z = R == 0.0f && !mpcVar.L;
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
                ofFloat.addUpdateListener(new grb(this, (byte) 18));
                this.e0.setDuration(200L);
            } else {
                valueAnimator2.setFloatValues(f, z ? 1.0f : 0.0f);
            }
            this.e0.start();
        }
        boolean z2 = this.f0 > 0.5f;
        if (this.h0 != z2) {
            this.h0 = z2;
            boolean z3 = cn.B(d7c.u0(d7c.b5, mpcVar.K0)) > 0.721f;
            boolean z4 = cn.B(d7c.s(d7c.u0(d7c.m8, mpcVar.K0), 855638016)) > 0.721f;
            if (!z2) {
                z3 = z4;
            }
            cn.r3(mpcVar.getWindow(), z3);
        }
        if (this.f0 > 0.0f) {
            int u0 = d7c.u0(d7c.b5, mpcVar.K0);
            Paint paint = this.a0;
            paint.setColor(u0);
            float max = (int) Math.max(0.0f, aqcVar.getTranslationY() + (cn.m - i) + ((1.0f - R()) * i) + mpcVar.n1 + cn.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(mpcVar.v0, cn.Y1(this.f0, r1, -cn.m), getMeasuredWidth() - mpcVar.v0, max, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (aqcVar.getTranslationY() + cn.m) - i);
        int M = cn.M(36.0f);
        int M2 = cn.M(4.0f);
        int i2 = (int) ((1.0f - R) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(cn.M(2.0f));
        gradientDrawable.setColor(mr2.p(d7c.u0(d7c.rj, mpcVar.K0), (int) (Color.alpha(r5) * R)));
        gradientDrawable.setBounds((getWidth() - M) / 2, hd9.v(10.0f, mpcVar.n1, i2), (getWidth() + M) / 2, cn.M(10.0f) + mpcVar.n1 + i2 + M2);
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
        cn.h3(new ulc(this, (byte) 5), 200L);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        mpc mpcVar = this.i0;
        GradientDrawable gradientDrawable = mpcVar.l1;
        aqc aqcVar = mpcVar.m1;
        if (aqcVar.c()) {
            mpcVar.n1 = aqcVar.getContentTopOffset();
            mpcVar.b.invalidate();
        }
        super.onDraw(canvas);
        float R = R();
        int i = mpcVar.k1;
        int i2 = (int) ((1.0f - R) * i);
        int i3 = cn.m - i;
        canvas.save();
        canvas.translate(0.0f, aqcVar.getTranslationY() + i3);
        mpcVar.t0.setBounds(0, (mpcVar.n1 - mpcVar.u0) + i2, getMeasuredWidth(), getMeasuredHeight() + (i3 < 0 ? -i3 : 0));
        mpcVar.t0.draw(canvas);
        if (R > 0.0f && R < 1.0f) {
            float M = cn.M(12.0f) * R;
            gradientDrawable.setColor(d7c.u0(d7c.b5, mpcVar.K0));
            float[] fArr = this.g0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(mpcVar.v0, mpcVar.n1 + i2, getWidth() - mpcVar.v0, cn.M(24.0f) + mpcVar.n1 + i2);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            mpc mpcVar = this.i0;
            if (mpcVar.n1 != 0 && motionEvent.getY() < mpcVar.n1) {
                mpcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // j5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = cn.m;
        int size = View.MeasureSpec.getSize(getMeasuredHeight()) - i5;
        int J = J();
        int i6 = (int) ((size + J) * 0.2f);
        this.c0 = true;
        int M = cn.M(20.0f);
        mpc mpcVar = this.i0;
        aqc aqcVar = mpcVar.m1;
        if (J > M) {
            aqcVar.a(true);
            mpcVar.s0 = false;
            this.b0 = true;
        } else {
            aqcVar.a(false);
            mpcVar.s0 = true;
            this.b0 = false;
        }
        aqcVar.setContentViewPaddingTop(i6);
        if (getPaddingTop() != i5) {
            int i7 = mpcVar.v0;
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
