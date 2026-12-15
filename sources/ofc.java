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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ofc extends jwa {
    public final Paint U;
    public boolean V;
    public boolean W;
    public boolean a0;
    public ValueAnimator b0;
    public float c0;
    public final float[] d0;
    public boolean e0;
    public final /* synthetic */ pfc f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ofc(pfc pfcVar, Context context) {
        super(context, null);
        this.f0 = pfcVar;
        this.U = new Paint(1);
        this.V = false;
        this.W = false;
        this.a0 = false;
        this.c0 = 0.0f;
        this.d0 = new float[8];
        setWillNotDraw(false);
        int i = pfcVar.s0;
        setPadding(i, 0, i, 0);
        setDelegate(new nfc(this));
    }

    public final float R() {
        pfc pfcVar = this.f0;
        return Math.min(1.0f, Math.max(0.0f, pfcVar.k1 / (pfcVar.h1 * 2.0f)));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        pfc pfcVar = this.f0;
        dgc dgcVar = pfcVar.j1;
        int i = pfcVar.h1;
        GradientDrawable gradientDrawable = pfcVar.i1;
        float R = R();
        boolean z = R == 0.0f && !pfcVar.I;
        if (this.a0 != z) {
            ValueAnimator valueAnimator = this.b0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a0 = z;
            ValueAnimator valueAnimator2 = this.b0;
            float f = this.c0;
            if (valueAnimator2 == null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                this.b0 = ofFloat;
                ofFloat.addUpdateListener(new mjb(this, (byte) 15));
                this.b0.setDuration(200L);
            } else {
                valueAnimator2.setFloatValues(f, z ? 1.0f : 0.0f);
            }
            this.b0.start();
        }
        boolean z2 = this.c0 > 0.5f;
        if (this.e0 != z2) {
            this.e0 = z2;
            boolean z3 = bm.B(vxb.u0(vxb.b5, pfcVar.H0)) > 0.721f;
            boolean z4 = bm.B(vxb.s(vxb.u0(vxb.m8, pfcVar.H0), 855638016)) > 0.721f;
            if (!z2) {
                z3 = z4;
            }
            bm.q3(pfcVar.getWindow(), z3);
        }
        if (this.c0 > 0.0f) {
            int u0 = vxb.u0(vxb.b5, pfcVar.H0);
            Paint paint = this.U;
            paint.setColor(u0);
            float max = (int) Math.max(0.0f, dgcVar.getTranslationY() + (bm.m - i) + ((1.0f - R()) * i) + pfcVar.k1 + bm.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(pfcVar.s0, bm.X1(this.c0, r1, -bm.m), getMeasuredWidth() - pfcVar.s0, max, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (dgcVar.getTranslationY() + bm.m) - i);
        int M = bm.M(36.0f);
        int M2 = bm.M(4.0f);
        int i2 = (int) ((1.0f - R) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(bm.M(2.0f));
        gradientDrawable.setColor(hp2.o(vxb.u0(vxb.rj, pfcVar.H0), (int) (Color.alpha(r5) * R)));
        gradientDrawable.setBounds((getWidth() - M) / 2, ms9.v(10.0f, pfcVar.k1, i2), (getWidth() + M) / 2, bm.M(10.0f) + pfcVar.k1 + i2 + M2);
        gradientDrawable.draw(canvas2);
        canvas2.restore();
    }

    @Override // android.view.View
    public final float getTranslationY() {
        return this.f0.j1.getTranslationY();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        bm.g3(new vtb(this, (byte) 23), 200L);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        pfc pfcVar = this.f0;
        GradientDrawable gradientDrawable = pfcVar.i1;
        dgc dgcVar = pfcVar.j1;
        if (dgcVar.c()) {
            pfcVar.k1 = dgcVar.getContentTopOffset();
            pfcVar.b.invalidate();
        }
        super.onDraw(canvas);
        float R = R();
        int i = pfcVar.h1;
        int i2 = (int) ((1.0f - R) * i);
        int i3 = bm.m - i;
        canvas.save();
        canvas.translate(0.0f, dgcVar.getTranslationY() + i3);
        pfcVar.q0.setBounds(0, (pfcVar.k1 - pfcVar.r0) + i2, getMeasuredWidth(), getMeasuredHeight() + (i3 < 0 ? -i3 : 0));
        pfcVar.q0.draw(canvas);
        if (R > 0.0f && R < 1.0f) {
            float M = bm.M(12.0f) * R;
            gradientDrawable.setColor(vxb.u0(vxb.b5, pfcVar.H0));
            float[] fArr = this.d0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(pfcVar.s0, pfcVar.k1 + i2, getWidth() - pfcVar.s0, bm.M(24.0f) + pfcVar.k1 + i2);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            pfc pfcVar = this.f0;
            if (pfcVar.k1 != 0 && motionEvent.getY() < pfcVar.k1) {
                pfcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // jwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = bm.m;
        int size = View.MeasureSpec.getSize(getMeasuredHeight()) - i5;
        int J = J();
        int i6 = (int) ((size + J) * 0.2f);
        this.W = true;
        int M = bm.M(20.0f);
        pfc pfcVar = this.f0;
        dgc dgcVar = pfcVar.j1;
        if (J > M) {
            dgcVar.a(true);
            pfcVar.p0 = false;
            this.V = true;
        } else {
            dgcVar.a(false);
            pfcVar.p0 = true;
            this.V = false;
        }
        dgcVar.setContentViewPaddingTop(i6);
        if (getPaddingTop() != i5) {
            int i7 = pfcVar.s0;
            setPadding(i7, i5, i7, 0);
        }
        this.W = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.f0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.W) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        this.f0.j1.setTranslationY(f);
        invalidate();
    }
}
