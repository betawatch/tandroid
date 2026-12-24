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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class qnb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final /* synthetic */ xnb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qnb(xnb xnbVar, Activity activity) {
        super(activity);
        this.e = xnbVar;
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
            setBackground(p0c.Z(bm.M(12.0f), -16777216));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        xnb xnbVar = this.e;
        if (view == xnbVar.i0) {
            float f = xnbVar.W ? bm.m : 0.0f;
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + bm.M(72.0f), new int[]{TLObject.FLAG_30, 0}, new float[]{f / (bm.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(xw7.d4);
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
        xnb xnbVar = this.e;
        int i5 = xnbVar.W ? xnbVar.a0 : 0;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        xnbVar.i0.layout(0, 0, xnbVar.T, xnbVar.U);
        xnbVar.i0.setPivotX(xnbVar.T * 0.5f);
        FrameLayout frameLayout = xnbVar.j0;
        frameLayout.layout(0, i5, xnbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = xnbVar.l0;
        frameLayout2.layout(0, xnbVar.U - frameLayout2.getMeasuredHeight(), xnbVar.T, xnbVar.U);
        FrameLayout frameLayout3 = xnbVar.n0;
        int i6 = xnbVar.U;
        frameLayout3.layout(0, i6, xnbVar.T, frameLayout3.getMeasuredHeight() + i6);
        xnbVar.m0.layout(0, 0, xnbVar.T, xnbVar.U);
        g19 g19Var = xnbVar.u0;
        if (g19Var != null) {
            g19Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        xnbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        wc1 wc1Var = xnbVar.d1.N;
        if (wc1Var != null) {
            wc1Var.layout(0, 0, xnbVar.T, xnbVar.U);
            xnbVar.d1.y();
        }
        jj8 jj8Var = xnbVar.C1;
        if (jj8Var != null) {
            jj8Var.layout(0, 0, jj8Var.getMeasuredWidth(), xnbVar.C1.getMeasuredHeight());
        }
        bnb bnbVar = xnbVar.w1;
        if (bnbVar != null) {
            bnbVar.layout(0, 0, bnbVar.getMeasuredWidth(), xnbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof c16) {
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
        xnb xnbVar = this.e;
        a(xnbVar.i0, xnbVar.T, xnbVar.U);
        xnbVar.h();
        a(xnbVar.j0, xnbVar.T, bm.M(150.0f));
        a(xnbVar.l0, xnbVar.T, bm.M(220.0f));
        a(xnbVar.n0, xnbVar.T, xnbVar.V);
        a(xnbVar.m0, xnbVar.T, xnbVar.U);
        a(xnbVar.s.c, size, size2);
        g19 g19Var = xnbVar.u0;
        if (g19Var != null) {
            a(g19Var, size, size2);
        }
        wc1 wc1Var = xnbVar.d1.N;
        if (wc1Var != null) {
            a(wc1Var, xnbVar.T, xnbVar.U);
        }
        jj8 jj8Var = xnbVar.C1;
        if (jj8Var != null) {
            a(jj8Var, size, size2);
        }
        bnb bnbVar = xnbVar.w1;
        if (bnbVar != null) {
            a(bnbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof c16) {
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
        xnb xnbVar = this.e;
        xnbVar.L = i;
        xnbVar.m();
        xnbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / bm.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
