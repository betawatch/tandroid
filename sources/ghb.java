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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class ghb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final /* synthetic */ ohb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ghb(ohb ohbVar, Activity activity) {
        super(activity);
        this.e = ohbVar;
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
            setBackground(wtb.b0(pl.M(12.0f), -16777216));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        ohb ohbVar = this.e;
        if (view == ohbVar.i0) {
            float f = ohbVar.W ? pl.m : 0.0f;
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + pl.M(72.0f), new int[]{TLObject.FLAG_30, 0}, new float[]{f / (pl.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(es7.d4);
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, getWidth(), pl.M(84.0f) + f);
            canvas.drawRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), paint);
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
        ohb ohbVar = this.e;
        int i5 = ohbVar.W ? ohbVar.a0 : 0;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ohbVar.i0.layout(0, 0, ohbVar.T, ohbVar.U);
        ohbVar.i0.setPivotX(ohbVar.T * 0.5f);
        FrameLayout frameLayout = ohbVar.j0;
        frameLayout.layout(0, i5, ohbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = ohbVar.l0;
        frameLayout2.layout(0, ohbVar.U - frameLayout2.getMeasuredHeight(), ohbVar.T, ohbVar.U);
        FrameLayout frameLayout3 = ohbVar.n0;
        int i6 = ohbVar.U;
        frameLayout3.layout(0, i6, ohbVar.T, frameLayout3.getMeasuredHeight() + i6);
        ohbVar.m0.layout(0, 0, ohbVar.T, ohbVar.U);
        yv8 yv8Var = ohbVar.u0;
        if (yv8Var != null) {
            yv8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        ohbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        mc1 mc1Var = ohbVar.d1.N;
        if (mc1Var != null) {
            mc1Var.layout(0, 0, ohbVar.T, ohbVar.U);
            ohbVar.d1.y();
        }
        ce8 ce8Var = ohbVar.C1;
        if (ce8Var != null) {
            ce8Var.layout(0, 0, ce8Var.getMeasuredWidth(), ohbVar.C1.getMeasuredHeight());
        }
        sgb sgbVar = ohbVar.w1;
        if (sgbVar != null) {
            sgbVar.layout(0, 0, sgbVar.getMeasuredWidth(), ohbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof zx5) {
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
        ohb ohbVar = this.e;
        a(ohbVar.i0, ohbVar.T, ohbVar.U);
        ohbVar.h();
        a(ohbVar.j0, ohbVar.T, pl.M(150.0f));
        a(ohbVar.l0, ohbVar.T, pl.M(220.0f));
        a(ohbVar.n0, ohbVar.T, ohbVar.V);
        a(ohbVar.m0, ohbVar.T, ohbVar.U);
        a(ohbVar.s.c, size, size2);
        yv8 yv8Var = ohbVar.u0;
        if (yv8Var != null) {
            a(yv8Var, size, size2);
        }
        mc1 mc1Var = ohbVar.d1.N;
        if (mc1Var != null) {
            a(mc1Var, ohbVar.T, ohbVar.U);
        }
        ce8 ce8Var = ohbVar.C1;
        if (ce8Var != null) {
            a(ce8Var, size, size2);
        }
        sgb sgbVar = ohbVar.w1;
        if (sgbVar != null) {
            a(sgbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof zx5) {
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
        ohb ohbVar = this.e;
        ohbVar.L = i;
        ohbVar.m();
        ohbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / pl.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
