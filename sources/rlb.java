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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class rlb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final /* synthetic */ zlb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rlb(zlb zlbVar, Activity activity) {
        super(activity);
        this.e = zlbVar;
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
            setBackground(gyb.Y(bm.M(12.0f), -16777216));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        zlb zlbVar = this.e;
        if (view == zlbVar.i0) {
            float f = zlbVar.W ? bm.m : 0.0f;
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + bm.M(72.0f), new int[]{TLObject.FLAG_30, 0}, new float[]{f / (bm.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(uv7.d4);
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
        zlb zlbVar = this.e;
        int i5 = zlbVar.W ? zlbVar.a0 : 0;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        zlbVar.i0.layout(0, 0, zlbVar.T, zlbVar.U);
        zlbVar.i0.setPivotX(zlbVar.T * 0.5f);
        FrameLayout frameLayout = zlbVar.j0;
        frameLayout.layout(0, i5, zlbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = zlbVar.l0;
        frameLayout2.layout(0, zlbVar.U - frameLayout2.getMeasuredHeight(), zlbVar.T, zlbVar.U);
        FrameLayout frameLayout3 = zlbVar.n0;
        int i6 = zlbVar.U;
        frameLayout3.layout(0, i6, zlbVar.T, frameLayout3.getMeasuredHeight() + i6);
        zlbVar.m0.layout(0, 0, zlbVar.T, zlbVar.U);
        sz8 sz8Var = zlbVar.u0;
        if (sz8Var != null) {
            sz8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        zlbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        zc1 zc1Var = zlbVar.d1.N;
        if (zc1Var != null) {
            zc1Var.layout(0, 0, zlbVar.T, zlbVar.U);
            zlbVar.d1.y();
        }
        uh8 uh8Var = zlbVar.C1;
        if (uh8Var != null) {
            uh8Var.layout(0, 0, uh8Var.getMeasuredWidth(), zlbVar.C1.getMeasuredHeight());
        }
        dlb dlbVar = zlbVar.w1;
        if (dlbVar != null) {
            dlbVar.layout(0, 0, dlbVar.getMeasuredWidth(), zlbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof r06) {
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
        zlb zlbVar = this.e;
        a(zlbVar.i0, zlbVar.T, zlbVar.U);
        zlbVar.h();
        a(zlbVar.j0, zlbVar.T, bm.M(150.0f));
        a(zlbVar.l0, zlbVar.T, bm.M(220.0f));
        a(zlbVar.n0, zlbVar.T, zlbVar.V);
        a(zlbVar.m0, zlbVar.T, zlbVar.U);
        a(zlbVar.s.c, size, size2);
        sz8 sz8Var = zlbVar.u0;
        if (sz8Var != null) {
            a(sz8Var, size, size2);
        }
        zc1 zc1Var = zlbVar.d1.N;
        if (zc1Var != null) {
            a(zc1Var, zlbVar.T, zlbVar.U);
        }
        uh8 uh8Var = zlbVar.C1;
        if (uh8Var != null) {
            a(uh8Var, size, size2);
        }
        dlb dlbVar = zlbVar.w1;
        if (dlbVar != null) {
            a(dlbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof r06) {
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
        zlb zlbVar = this.e;
        zlbVar.L = i;
        zlbVar.m();
        zlbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / bm.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
