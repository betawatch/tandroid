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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class ngb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final /* synthetic */ vgb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ngb(vgb vgbVar, Activity activity) {
        super(activity);
        this.e = vgbVar;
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
            setBackground(etb.b0(gl.M(12.0f), -16777216));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        vgb vgbVar = this.e;
        if (view == vgbVar.i0) {
            float f = vgbVar.W ? gl.m : 0.0f;
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + gl.M(72.0f), new int[]{TLObject.FLAG_30, 0}, new float[]{f / (gl.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(or7.d4);
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, getWidth(), gl.M(84.0f) + f);
            canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), paint);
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
        vgb vgbVar = this.e;
        int i5 = vgbVar.W ? vgbVar.a0 : 0;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        vgbVar.i0.layout(0, 0, vgbVar.T, vgbVar.U);
        vgbVar.i0.setPivotX(vgbVar.T * 0.5f);
        FrameLayout frameLayout = vgbVar.j0;
        frameLayout.layout(0, i5, vgbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = vgbVar.l0;
        frameLayout2.layout(0, vgbVar.U - frameLayout2.getMeasuredHeight(), vgbVar.T, vgbVar.U);
        FrameLayout frameLayout3 = vgbVar.n0;
        int i6 = vgbVar.U;
        frameLayout3.layout(0, i6, vgbVar.T, frameLayout3.getMeasuredHeight() + i6);
        vgbVar.m0.layout(0, 0, vgbVar.T, vgbVar.U);
        iv8 iv8Var = vgbVar.u0;
        if (iv8Var != null) {
            iv8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        vgbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        zb1 zb1Var = vgbVar.d1.N;
        if (zb1Var != null) {
            zb1Var.layout(0, 0, vgbVar.T, vgbVar.U);
            vgbVar.d1.y();
        }
        md8 md8Var = vgbVar.C1;
        if (md8Var != null) {
            md8Var.layout(0, 0, md8Var.getMeasuredWidth(), vgbVar.C1.getMeasuredHeight());
        }
        zfb zfbVar = vgbVar.w1;
        if (zfbVar != null) {
            zfbVar.layout(0, 0, zfbVar.getMeasuredWidth(), vgbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof dx5) {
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
        vgb vgbVar = this.e;
        a(vgbVar.i0, vgbVar.T, vgbVar.U);
        vgbVar.h();
        a(vgbVar.j0, vgbVar.T, gl.M(150.0f));
        a(vgbVar.l0, vgbVar.T, gl.M(220.0f));
        a(vgbVar.n0, vgbVar.T, vgbVar.V);
        a(vgbVar.m0, vgbVar.T, vgbVar.U);
        a(vgbVar.s.c, size, size2);
        iv8 iv8Var = vgbVar.u0;
        if (iv8Var != null) {
            a(iv8Var, size, size2);
        }
        zb1 zb1Var = vgbVar.d1.N;
        if (zb1Var != null) {
            a(zb1Var, vgbVar.T, vgbVar.U);
        }
        md8 md8Var = vgbVar.C1;
        if (md8Var != null) {
            a(md8Var, size, size2);
        }
        zfb zfbVar = vgbVar.w1;
        if (zfbVar != null) {
            a(zfbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof dx5) {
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
        vgb vgbVar = this.e;
        vgbVar.L = i;
        vgbVar.m();
        vgbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / gl.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
