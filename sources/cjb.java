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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class cjb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final /* synthetic */ kjb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cjb(kjb kjbVar, Activity activity) {
        super(activity);
        this.e = kjbVar;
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
            setBackground(svb.b0(ul.M(12.0f), -16777216));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        kjb kjbVar = this.e;
        if (view == kjbVar.i0) {
            float f = kjbVar.W ? ul.m : 0.0f;
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + ul.M(72.0f), new int[]{TLObject.FLAG_30, 0}, new float[]{f / (ul.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(yt7.d4);
            RectF rectF = ul.P;
            rectF.set(0.0f, 0.0f, getWidth(), ul.M(84.0f) + f);
            canvas.drawRoundRect(rectF, ul.M(12.0f), ul.M(12.0f), paint);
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
        kjb kjbVar = this.e;
        int i5 = kjbVar.W ? kjbVar.a0 : 0;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        kjbVar.i0.layout(0, 0, kjbVar.T, kjbVar.U);
        kjbVar.i0.setPivotX(kjbVar.T * 0.5f);
        FrameLayout frameLayout = kjbVar.j0;
        frameLayout.layout(0, i5, kjbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = kjbVar.l0;
        frameLayout2.layout(0, kjbVar.U - frameLayout2.getMeasuredHeight(), kjbVar.T, kjbVar.U);
        FrameLayout frameLayout3 = kjbVar.n0;
        int i6 = kjbVar.U;
        frameLayout3.layout(0, i6, kjbVar.T, frameLayout3.getMeasuredHeight() + i6);
        kjbVar.m0.layout(0, 0, kjbVar.T, kjbVar.U);
        ox8 ox8Var = kjbVar.u0;
        if (ox8Var != null) {
            ox8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        kjbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        rc1 rc1Var = kjbVar.d1.N;
        if (rc1Var != null) {
            rc1Var.layout(0, 0, kjbVar.T, kjbVar.U);
            kjbVar.d1.y();
        }
        rf8 rf8Var = kjbVar.C1;
        if (rf8Var != null) {
            rf8Var.layout(0, 0, rf8Var.getMeasuredWidth(), kjbVar.C1.getMeasuredHeight());
        }
        oib oibVar = kjbVar.w1;
        if (oibVar != null) {
            oibVar.layout(0, 0, oibVar.getMeasuredWidth(), kjbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof oy5) {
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
        kjb kjbVar = this.e;
        a(kjbVar.i0, kjbVar.T, kjbVar.U);
        kjbVar.h();
        a(kjbVar.j0, kjbVar.T, ul.M(150.0f));
        a(kjbVar.l0, kjbVar.T, ul.M(220.0f));
        a(kjbVar.n0, kjbVar.T, kjbVar.V);
        a(kjbVar.m0, kjbVar.T, kjbVar.U);
        a(kjbVar.s.c, size, size2);
        ox8 ox8Var = kjbVar.u0;
        if (ox8Var != null) {
            a(ox8Var, size, size2);
        }
        rc1 rc1Var = kjbVar.d1.N;
        if (rc1Var != null) {
            a(rc1Var, kjbVar.T, kjbVar.U);
        }
        rf8 rf8Var = kjbVar.C1;
        if (rf8Var != null) {
            a(rf8Var, size, size2);
        }
        oib oibVar = kjbVar.w1;
        if (oibVar != null) {
            a(oibVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof oy5) {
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
        kjb kjbVar = this.e;
        kjbVar.L = i;
        kjbVar.m();
        kjbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / ul.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
