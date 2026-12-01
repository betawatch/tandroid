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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qac extends vra {
    public final Paint m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public ValueAnimator q0;
    public float r0;
    public final float[] s0;
    public boolean t0;
    public final /* synthetic */ rac u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qac(rac racVar, Context context) {
        super(context, null);
        this.u0 = racVar;
        this.m0 = new Paint(1);
        this.n0 = false;
        this.o0 = false;
        this.p0 = false;
        this.r0 = 0.0f;
        this.s0 = new float[8];
        setWillNotDraw(false);
        int i = racVar.s0;
        setPadding(i, 0, i, 0);
        setDelegate(new pac(this));
    }

    public final float X() {
        rac racVar = this.u0;
        return Math.min(1.0f, Math.max(0.0f, racVar.k1 / (racVar.h1 * 2.0f)));
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        rac racVar = this.u0;
        fbc fbcVar = racVar.j1;
        int i = racVar.h1;
        GradientDrawable gradientDrawable = racVar.i1;
        float X = X();
        boolean z = X == 0.0f && !racVar.I;
        if (this.p0 != z) {
            ValueAnimator valueAnimator = this.q0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.p0 = z;
            ValueAnimator valueAnimator2 = this.q0;
            float f = this.r0;
            if (valueAnimator2 == null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                this.q0 = ofFloat;
                ofFloat.addUpdateListener(new y1c(this, (byte) 7));
                this.q0.setDuration(200L);
            } else {
                valueAnimator2.setFloatValues(f, z ? 1.0f : 0.0f);
            }
            this.q0.start();
        }
        boolean z2 = this.r0 > 0.5f;
        if (this.t0 != z2) {
            this.t0 = z2;
            boolean z3 = gl.B(ctb.v0(ctb.h5, racVar.H0)) > 0.721f;
            boolean z4 = gl.B(ctb.v(ctb.v0(ctb.s8, racVar.H0), 855638016)) > 0.721f;
            if (!z2) {
                z3 = z4;
            }
            gl.o3(racVar.getWindow(), z3);
        }
        if (this.r0 > 0.0f) {
            int v0 = ctb.v0(ctb.h5, racVar.H0);
            Paint paint = this.m0;
            paint.setColor(v0);
            float max = (int) Math.max(0.0f, fbcVar.getTranslationY() + (gl.m - i) + ((1.0f - X()) * i) + racVar.k1 + gl.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(racVar.s0, gl.V1(this.r0, r1, -gl.m), getMeasuredWidth() - racVar.s0, max, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (fbcVar.getTranslationY() + gl.m) - i);
        int M = gl.M(36.0f);
        int M2 = gl.M(4.0f);
        int i2 = (int) ((1.0f - X) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(gl.M(2.0f));
        gradientDrawable.setColor(yn2.o(ctb.v0(ctb.zj, racVar.H0), (int) (Color.alpha(r5) * X)));
        gradientDrawable.setBounds((getWidth() - M) / 2, mm9.v(10.0f, racVar.k1, i2), (getWidth() + M) / 2, gl.M(10.0f) + racVar.k1 + i2 + M2);
        gradientDrawable.draw(canvas2);
        canvas2.restore();
    }

    @Override // android.view.View
    public final float getTranslationY() {
        return this.u0.j1.getTranslationY();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        gl.e3(new ixb(this, (byte) 10), 200L);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        rac racVar = this.u0;
        GradientDrawable gradientDrawable = racVar.i1;
        fbc fbcVar = racVar.j1;
        if (fbcVar.c()) {
            racVar.k1 = fbcVar.getContentTopOffset();
            racVar.b.invalidate();
        }
        super.onDraw(canvas);
        float X = X();
        int i = racVar.h1;
        int i2 = (int) ((1.0f - X) * i);
        int i3 = gl.m - i;
        canvas.save();
        canvas.translate(0.0f, fbcVar.getTranslationY() + i3);
        racVar.q0.setBounds(0, (racVar.k1 - racVar.r0) + i2, getMeasuredWidth(), getMeasuredHeight() + (i3 < 0 ? -i3 : 0));
        racVar.q0.draw(canvas);
        if (X > 0.0f && X < 1.0f) {
            float M = gl.M(12.0f) * X;
            gradientDrawable.setColor(ctb.v0(ctb.h5, racVar.H0));
            float[] fArr = this.s0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(racVar.s0, racVar.k1 + i2, getWidth() - racVar.s0, gl.M(24.0f) + racVar.k1 + i2);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            rac racVar = this.u0;
            if (racVar.k1 != 0 && motionEvent.getY() < racVar.k1) {
                racVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // vra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = gl.m;
        int size = View.MeasureSpec.getSize(getMeasuredHeight()) - i5;
        int Q = Q();
        int i6 = (int) ((size + Q) * 0.2f);
        this.o0 = true;
        int M = gl.M(20.0f);
        rac racVar = this.u0;
        fbc fbcVar = racVar.j1;
        if (Q > M) {
            fbcVar.a(true);
            racVar.p0 = false;
            this.n0 = true;
        } else {
            fbcVar.a(false);
            racVar.p0 = true;
            this.n0 = false;
        }
        fbcVar.setContentViewPaddingTop(i6);
        if (getPaddingTop() != i5) {
            int i7 = racVar.s0;
            setPadding(i7, i5, i7, 0);
        }
        this.o0 = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.u0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.o0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        this.u0.j1.setTranslationY(f);
        invalidate();
    }
}
