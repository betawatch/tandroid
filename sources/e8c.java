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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e8c extends jpa {
    public final Paint g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public ValueAnimator k0;
    public float l0;
    public final float[] m0;
    public boolean n0;
    public final /* synthetic */ f8c o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8c(f8c f8cVar, Context context) {
        super(context, null);
        this.o0 = f8cVar;
        this.g0 = new Paint(1);
        this.h0 = false;
        this.i0 = false;
        this.j0 = false;
        this.l0 = 0.0f;
        this.m0 = new float[8];
        setWillNotDraw(false);
        int i = f8cVar.u0;
        setPadding(i, 0, i, 0);
        setDelegate(new d8c(this));
    }

    public final float X() {
        f8c f8cVar = this.o0;
        return Math.min(1.0f, Math.max(0.0f, f8cVar.o1 / (f8cVar.l1 * 2.0f)));
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        f8c f8cVar = this.o0;
        t8c t8cVar = f8cVar.n1;
        int i = f8cVar.l1;
        GradientDrawable gradientDrawable = f8cVar.m1;
        float X = X();
        boolean z = X == 0.0f && !f8cVar.J;
        if (this.j0 != z) {
            ValueAnimator valueAnimator = this.k0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = z;
            ValueAnimator valueAnimator2 = this.k0;
            float f = this.l0;
            if (valueAnimator2 == null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                this.k0 = ofFloat;
                ofFloat.addUpdateListener(new h2c(this, (byte) 3));
                this.k0.setDuration(200L);
            } else {
                valueAnimator2.setFloatValues(f, z ? 1.0f : 0.0f);
            }
            this.k0.start();
        }
        boolean z2 = this.l0 > 0.5f;
        if (this.n0 != z2) {
            this.n0 = z2;
            boolean z3 = gl.B(pqb.v0(pqb.h5, f8cVar.J0)) > 0.721f;
            boolean z4 = gl.B(pqb.v(pqb.v0(pqb.s8, f8cVar.J0), 855638016)) > 0.721f;
            if (!z2) {
                z3 = z4;
            }
            gl.o3(f8cVar.getWindow(), z3);
        }
        if (this.l0 > 0.0f) {
            int v0 = pqb.v0(pqb.h5, f8cVar.J0);
            Paint paint = this.g0;
            paint.setColor(v0);
            float max = (int) Math.max(0.0f, t8cVar.getTranslationY() + (gl.m - i) + ((1.0f - X()) * i) + f8cVar.o1 + gl.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(f8cVar.u0, gl.V1(this.l0, r1, -gl.m), getMeasuredWidth() - f8cVar.u0, max, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (t8cVar.getTranslationY() + gl.m) - i);
        int M = gl.M(36.0f);
        int M2 = gl.M(4.0f);
        int i2 = (int) ((1.0f - X) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(gl.M(2.0f));
        gradientDrawable.setColor(en2.o(pqb.v0(pqb.zj, f8cVar.J0), (int) (Color.alpha(r5) * X)));
        gradientDrawable.setBounds((getWidth() - M) / 2, ck9.w(10.0f, f8cVar.o1, i2), (getWidth() + M) / 2, gl.M(10.0f) + f8cVar.o1 + i2 + M2);
        gradientDrawable.draw(canvas2);
        canvas2.restore();
    }

    @Override // android.view.View
    public final float getTranslationY() {
        return this.o0.n1.getTranslationY();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        gl.e3(new l1c(this, (byte) 6), 200L);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        f8c f8cVar = this.o0;
        GradientDrawable gradientDrawable = f8cVar.m1;
        t8c t8cVar = f8cVar.n1;
        if (t8cVar.c()) {
            f8cVar.o1 = t8cVar.getContentTopOffset();
            f8cVar.b.invalidate();
        }
        super.onDraw(canvas);
        float X = X();
        int i = f8cVar.l1;
        int i2 = (int) ((1.0f - X) * i);
        int i3 = gl.m - i;
        canvas.save();
        canvas.translate(0.0f, t8cVar.getTranslationY() + i3);
        f8cVar.s0.setBounds(0, (f8cVar.o1 - f8cVar.t0) + i2, getMeasuredWidth(), getMeasuredHeight() + (i3 < 0 ? -i3 : 0));
        f8cVar.s0.draw(canvas);
        if (X > 0.0f && X < 1.0f) {
            float M = gl.M(12.0f) * X;
            gradientDrawable.setColor(pqb.v0(pqb.h5, f8cVar.J0));
            float[] fArr = this.m0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(f8cVar.u0, f8cVar.o1 + i2, getWidth() - f8cVar.u0, gl.M(24.0f) + f8cVar.o1 + i2);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            f8c f8cVar = this.o0;
            if (f8cVar.o1 != 0 && motionEvent.getY() < f8cVar.o1) {
                f8cVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // jpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = gl.m;
        int size = View.MeasureSpec.getSize(getMeasuredHeight()) - i5;
        int Q = Q();
        int i6 = (int) ((size + Q) * 0.2f);
        this.i0 = true;
        int M = gl.M(20.0f);
        f8c f8cVar = this.o0;
        t8c t8cVar = f8cVar.n1;
        if (Q > M) {
            t8cVar.a(true);
            f8cVar.r0 = false;
            this.h0 = true;
        } else {
            t8cVar.a(false);
            f8cVar.r0 = true;
            this.h0 = false;
        }
        t8cVar.setContentViewPaddingTop(i6);
        if (getPaddingTop() != i5) {
            int i7 = f8cVar.u0;
            setPadding(i7, i5, i7, 0);
        }
        this.i0 = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.o0.J && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        this.o0.n1.setTranslationY(f);
        invalidate();
    }
}
