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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fub extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final /* synthetic */ nub e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fub(nub nubVar, Activity activity) {
        super(activity);
        this.e = nubVar;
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
        if (this.e.N) {
            setBackground(null);
        } else {
            setBackground(fqd.Z(an.M(12.0f), -16777216));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        nub nubVar = this.e;
        if (view == nubVar.l0) {
            float f = nubVar.Z ? an.m : 0.0f;
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + an.M(72.0f), new int[]{TLObject.FLAG_30, 0}, new float[]{f / (an.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(q28.d4);
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, getWidth(), an.M(84.0f) + f);
            canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), paint);
        }
        return drawChild;
    }

    @Override // android.view.View
    public final void invalidate() {
        ValueAnimator valueAnimator = this.e.I;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        nub nubVar = this.e;
        int i5 = nubVar.Z ? nubVar.d0 : 0;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        nubVar.l0.layout(0, 0, nubVar.W, nubVar.X);
        nubVar.l0.setPivotX(nubVar.W * 0.5f);
        FrameLayout frameLayout = nubVar.m0;
        frameLayout.layout(0, i5, nubVar.W, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = nubVar.o0;
        frameLayout2.layout(0, nubVar.X - frameLayout2.getMeasuredHeight(), nubVar.W, nubVar.X);
        FrameLayout frameLayout3 = nubVar.q0;
        int i6 = nubVar.X;
        frameLayout3.layout(0, i6, nubVar.W, frameLayout3.getMeasuredHeight() + i6);
        nubVar.p0.layout(0, 0, nubVar.W, nubVar.X);
        v69 v69Var = nubVar.x0;
        if (v69Var != null) {
            v69Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        nubVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        ie1 ie1Var = nubVar.g1.Q;
        if (ie1Var != null) {
            ie1Var.layout(0, 0, nubVar.W, nubVar.X);
            nubVar.g1.y();
        }
        so8 so8Var = nubVar.F1;
        if (so8Var != null) {
            so8Var.layout(0, 0, so8Var.getMeasuredWidth(), nubVar.F1.getMeasuredHeight());
        }
        rtb rtbVar = nubVar.z1;
        if (rtbVar != null) {
            rtbVar.layout(0, 0, rtbVar.getMeasuredWidth(), nubVar.z1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof s66) {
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
        nub nubVar = this.e;
        a(nubVar.l0, nubVar.W, nubVar.X);
        nubVar.h();
        a(nubVar.m0, nubVar.W, an.M(150.0f));
        a(nubVar.o0, nubVar.W, an.M(220.0f));
        a(nubVar.q0, nubVar.W, nubVar.Y);
        a(nubVar.p0, nubVar.W, nubVar.X);
        a(nubVar.s.c, size, size2);
        v69 v69Var = nubVar.x0;
        if (v69Var != null) {
            a(v69Var, size, size2);
        }
        ie1 ie1Var = nubVar.g1.Q;
        if (ie1Var != null) {
            a(ie1Var, nubVar.W, nubVar.X);
        }
        so8 so8Var = nubVar.F1;
        if (so8Var != null) {
            a(so8Var, size, size2);
        }
        rtb rtbVar = nubVar.z1;
        if (rtbVar != null) {
            a(rtbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof s66) {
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
        nub nubVar = this.e;
        nubVar.O = i;
        nubVar.m();
        nubVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / an.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
