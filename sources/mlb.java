// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class mlb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final /* synthetic */ ulb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mlb(ulb ulbVar, Activity activity) {
        super(activity);
        this.e = ulbVar;
        this.c = new Paint(1);
    }

    public static void a(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_30));
    }

    public final void b(float f) {
        float f2 = this.a;
        this.b = f;
        super.setTranslationY(f2 + f);
    }

    public final void c() {
        if (this.e.K) {
            setBackground(null);
        } else {
            setBackground(cyb.Y(bm.M(12.0f), -16777216));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        ulb ulbVar = this.e;
        if (view == ulbVar.i0) {
            float f = ulbVar.W ? bm.m : 0.0f;
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + bm.M(72.0f), new int[]{TLObject.FLAG_30, 0}, new float[]{f / (bm.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(rv7.d4);
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), bm.M(84.0f) + f);
            canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
        }
        return drawChild;
    }

    @Override // android.view.View
    public final void invalidate() {
        ValueAnimator valueAnimator = this.e.F;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ulb ulbVar = this.e;
        int i5 = ulbVar.W ? ulbVar.a0 : 0;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ulbVar.i0.layout(0, 0, ulbVar.T, ulbVar.U);
        ulbVar.i0.setPivotX(ulbVar.T * 0.5f);
        FrameLayout frameLayout = ulbVar.j0;
        frameLayout.layout(0, i5, ulbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = ulbVar.l0;
        frameLayout2.layout(0, ulbVar.U - frameLayout2.getMeasuredHeight(), ulbVar.T, ulbVar.U);
        FrameLayout frameLayout3 = ulbVar.n0;
        int i6 = ulbVar.U;
        frameLayout3.layout(0, i6, ulbVar.T, frameLayout3.getMeasuredHeight() + i6);
        ulbVar.m0.layout(0, 0, ulbVar.T, ulbVar.U);
        pz8 pz8Var = ulbVar.u0;
        if (pz8Var != null) {
            pz8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        ulbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        zc1 zc1Var = ulbVar.d1.N;
        if (zc1Var != null) {
            zc1Var.layout(0, 0, ulbVar.T, ulbVar.U);
            ulbVar.d1.y();
        }
        rh8 rh8Var = ulbVar.C1;
        if (rh8Var != null) {
            rh8Var.layout(0, 0, rh8Var.getMeasuredWidth(), ulbVar.C1.getMeasuredHeight());
        }
        ykb ykbVar = ulbVar.w1;
        if (ykbVar != null) {
            ykbVar.layout(0, 0, ykbVar.getMeasuredWidth(), ulbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof o06) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            }
        }
        setPivotX(measuredWidth / 2.0f);
        setPivotY((-measuredHeight) * 0.2f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ulb ulbVar = this.e;
        a(ulbVar.i0, ulbVar.T, ulbVar.U);
        ulbVar.h();
        a(ulbVar.j0, ulbVar.T, bm.M(150.0f));
        a(ulbVar.l0, ulbVar.T, bm.M(220.0f));
        a(ulbVar.n0, ulbVar.T, ulbVar.V);
        a(ulbVar.m0, ulbVar.T, ulbVar.U);
        a(ulbVar.s.c, size, size2);
        pz8 pz8Var = ulbVar.u0;
        if (pz8Var != null) {
            a(pz8Var, size, size2);
        }
        zc1 zc1Var = ulbVar.d1.N;
        if (zc1Var != null) {
            a(zc1Var, ulbVar.T, ulbVar.U);
        }
        rh8 rh8Var = ulbVar.C1;
        if (rh8Var != null) {
            a(rh8Var, size, size2);
        }
        ykb ykbVar = ulbVar.w1;
        if (ykbVar != null) {
            a(ykbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof o06) {
                a(childAt, size, size2);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        this.a = f;
        super.setTranslationY(this.b + f);
        float i = Utilities.i((f / getMeasuredHeight()) * 4.0f, 1.0f, 0.0f);
        ulb ulbVar = this.e;
        ulbVar.L = i;
        ulbVar.m();
        ulbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / bm.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
