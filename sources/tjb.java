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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class tjb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final /* synthetic */ bkb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tjb(bkb bkbVar, Activity activity) {
        super(activity);
        this.e = bkbVar;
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
            setBackground(jwb.b0(am.M(12.0f), -16777216));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        bkb bkbVar = this.e;
        if (view == bkbVar.i0) {
            float f = bkbVar.W ? am.m : 0.0f;
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + am.M(72.0f), new int[]{TLObject.FLAG_30, 0}, new float[]{f / (am.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(ru7.d4);
            RectF rectF = am.P;
            rectF.set(0.0f, 0.0f, getWidth(), am.M(84.0f) + f);
            canvas.drawRoundRect(rectF, am.M(12.0f), am.M(12.0f), paint);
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
        bkb bkbVar = this.e;
        int i5 = bkbVar.W ? bkbVar.a0 : 0;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        bkbVar.i0.layout(0, 0, bkbVar.T, bkbVar.U);
        bkbVar.i0.setPivotX(bkbVar.T * 0.5f);
        FrameLayout frameLayout = bkbVar.j0;
        frameLayout.layout(0, i5, bkbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = bkbVar.l0;
        frameLayout2.layout(0, bkbVar.U - frameLayout2.getMeasuredHeight(), bkbVar.T, bkbVar.U);
        FrameLayout frameLayout3 = bkbVar.n0;
        int i6 = bkbVar.U;
        frameLayout3.layout(0, i6, bkbVar.T, frameLayout3.getMeasuredHeight() + i6);
        bkbVar.m0.layout(0, 0, bkbVar.T, bkbVar.U);
        ly8 ly8Var = bkbVar.u0;
        if (ly8Var != null) {
            ly8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        bkbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        wc1 wc1Var = bkbVar.d1.N;
        if (wc1Var != null) {
            wc1Var.layout(0, 0, bkbVar.T, bkbVar.U);
            bkbVar.d1.y();
        }
        ng8 ng8Var = bkbVar.C1;
        if (ng8Var != null) {
            ng8Var.layout(0, 0, ng8Var.getMeasuredWidth(), bkbVar.C1.getMeasuredHeight());
        }
        fjb fjbVar = bkbVar.w1;
        if (fjbVar != null) {
            fjbVar.layout(0, 0, fjbVar.getMeasuredWidth(), bkbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof qz5) {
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
        bkb bkbVar = this.e;
        a(bkbVar.i0, bkbVar.T, bkbVar.U);
        bkbVar.h();
        a(bkbVar.j0, bkbVar.T, am.M(150.0f));
        a(bkbVar.l0, bkbVar.T, am.M(220.0f));
        a(bkbVar.n0, bkbVar.T, bkbVar.V);
        a(bkbVar.m0, bkbVar.T, bkbVar.U);
        a(bkbVar.s.c, size, size2);
        ly8 ly8Var = bkbVar.u0;
        if (ly8Var != null) {
            a(ly8Var, size, size2);
        }
        wc1 wc1Var = bkbVar.d1.N;
        if (wc1Var != null) {
            a(wc1Var, bkbVar.T, bkbVar.U);
        }
        ng8 ng8Var = bkbVar.C1;
        if (ng8Var != null) {
            a(ng8Var, size, size2);
        }
        fjb fjbVar = bkbVar.w1;
        if (fjbVar != null) {
            a(fjbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof qz5) {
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
        bkb bkbVar = this.e;
        bkbVar.L = i;
        bkbVar.m();
        bkbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / am.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
