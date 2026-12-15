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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class plb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final /* synthetic */ xlb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public plb(xlb xlbVar, Activity activity) {
        super(activity);
        this.e = xlbVar;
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
            setBackground(eyb.Y(bm.M(12.0f), -16777216));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        xlb xlbVar = this.e;
        if (view == xlbVar.i0) {
            float f = xlbVar.W ? bm.m : 0.0f;
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + bm.M(72.0f), new int[]{TLObject.FLAG_30, 0}, new float[]{f / (bm.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(sv7.d4);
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
        xlb xlbVar = this.e;
        int i5 = xlbVar.W ? xlbVar.a0 : 0;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        xlbVar.i0.layout(0, 0, xlbVar.T, xlbVar.U);
        xlbVar.i0.setPivotX(xlbVar.T * 0.5f);
        FrameLayout frameLayout = xlbVar.j0;
        frameLayout.layout(0, i5, xlbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = xlbVar.l0;
        frameLayout2.layout(0, xlbVar.U - frameLayout2.getMeasuredHeight(), xlbVar.T, xlbVar.U);
        FrameLayout frameLayout3 = xlbVar.n0;
        int i6 = xlbVar.U;
        frameLayout3.layout(0, i6, xlbVar.T, frameLayout3.getMeasuredHeight() + i6);
        xlbVar.m0.layout(0, 0, xlbVar.T, xlbVar.U);
        qz8 qz8Var = xlbVar.u0;
        if (qz8Var != null) {
            qz8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        xlbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        zc1 zc1Var = xlbVar.d1.N;
        if (zc1Var != null) {
            zc1Var.layout(0, 0, xlbVar.T, xlbVar.U);
            xlbVar.d1.y();
        }
        sh8 sh8Var = xlbVar.C1;
        if (sh8Var != null) {
            sh8Var.layout(0, 0, sh8Var.getMeasuredWidth(), xlbVar.C1.getMeasuredHeight());
        }
        blb blbVar = xlbVar.w1;
        if (blbVar != null) {
            blbVar.layout(0, 0, blbVar.getMeasuredWidth(), xlbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof p06) {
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
        xlb xlbVar = this.e;
        a(xlbVar.i0, xlbVar.T, xlbVar.U);
        xlbVar.h();
        a(xlbVar.j0, xlbVar.T, bm.M(150.0f));
        a(xlbVar.l0, xlbVar.T, bm.M(220.0f));
        a(xlbVar.n0, xlbVar.T, xlbVar.V);
        a(xlbVar.m0, xlbVar.T, xlbVar.U);
        a(xlbVar.s.c, size, size2);
        qz8 qz8Var = xlbVar.u0;
        if (qz8Var != null) {
            a(qz8Var, size, size2);
        }
        zc1 zc1Var = xlbVar.d1.N;
        if (zc1Var != null) {
            a(zc1Var, xlbVar.T, xlbVar.U);
        }
        sh8 sh8Var = xlbVar.C1;
        if (sh8Var != null) {
            a(sh8Var, size, size2);
        }
        blb blbVar = xlbVar.w1;
        if (blbVar != null) {
            a(blbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof p06) {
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
        xlb xlbVar = this.e;
        xlbVar.L = i;
        xlbVar.m();
        xlbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / bm.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
