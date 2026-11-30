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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ifb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final /* synthetic */ qfb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ifb(qfb qfbVar, Activity activity) {
        super(activity);
        this.e = qfbVar;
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
            setBackground(xrb.b0(hl.M(12.0f), -16777216));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        qfb qfbVar = this.e;
        if (view == qfbVar.i0) {
            float f = qfbVar.W ? hl.m : 0.0f;
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + hl.M(72.0f), new int[]{TLObject.FLAG_30, 0}, new float[]{f / (hl.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(lq7.d4);
            RectF rectF = hl.P;
            rectF.set(0.0f, 0.0f, getWidth(), hl.M(84.0f) + f);
            canvas.drawRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), paint);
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
        qfb qfbVar = this.e;
        int i5 = qfbVar.W ? qfbVar.a0 : 0;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        qfbVar.i0.layout(0, 0, qfbVar.T, qfbVar.U);
        qfbVar.i0.setPivotX(qfbVar.T * 0.5f);
        FrameLayout frameLayout = qfbVar.j0;
        frameLayout.layout(0, i5, qfbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = qfbVar.l0;
        frameLayout2.layout(0, qfbVar.U - frameLayout2.getMeasuredHeight(), qfbVar.T, qfbVar.U);
        FrameLayout frameLayout3 = qfbVar.n0;
        int i6 = qfbVar.U;
        frameLayout3.layout(0, i6, qfbVar.T, frameLayout3.getMeasuredHeight() + i6);
        qfbVar.m0.layout(0, 0, qfbVar.T, qfbVar.U);
        eu8 eu8Var = qfbVar.u0;
        if (eu8Var != null) {
            eu8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        qfbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        ob1 ob1Var = qfbVar.d1.N;
        if (ob1Var != null) {
            ob1Var.layout(0, 0, qfbVar.T, qfbVar.U);
            qfbVar.d1.y();
        }
        hc8 hc8Var = qfbVar.C1;
        if (hc8Var != null) {
            hc8Var.layout(0, 0, hc8Var.getMeasuredWidth(), qfbVar.C1.getMeasuredHeight());
        }
        ueb uebVar = qfbVar.w1;
        if (uebVar != null) {
            uebVar.layout(0, 0, uebVar.getMeasuredWidth(), qfbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof fw5) {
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
        qfb qfbVar = this.e;
        a(qfbVar.i0, qfbVar.T, qfbVar.U);
        qfbVar.h();
        a(qfbVar.j0, qfbVar.T, hl.M(150.0f));
        a(qfbVar.l0, qfbVar.T, hl.M(220.0f));
        a(qfbVar.n0, qfbVar.T, qfbVar.V);
        a(qfbVar.m0, qfbVar.T, qfbVar.U);
        a(qfbVar.s.c, size, size2);
        eu8 eu8Var = qfbVar.u0;
        if (eu8Var != null) {
            a(eu8Var, size, size2);
        }
        ob1 ob1Var = qfbVar.d1.N;
        if (ob1Var != null) {
            a(ob1Var, qfbVar.T, qfbVar.U);
        }
        hc8 hc8Var = qfbVar.C1;
        if (hc8Var != null) {
            a(hc8Var, size, size2);
        }
        ueb uebVar = qfbVar.w1;
        if (uebVar != null) {
            a(uebVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof fw5) {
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
        qfb qfbVar = this.e;
        qfbVar.L = i;
        qfbVar.m();
        qfbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / hl.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
