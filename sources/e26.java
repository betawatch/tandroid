// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e26 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oh8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e26(oh8 oh8Var, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = oh8Var;
                super(context);
                setWillNotDraw(false);
                break;
            default:
                this.b = oh8Var;
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                oh8 oh8Var = this.b;
                Paint paint = oh8Var.g1;
                p18 p18Var = oh8Var.Y0;
                paint.setAlpha((int) ((1.0f - oh8Var.i1) * p18Var.getAlpha() * 102.0f));
                RectF rectF = pm.P;
                p18Var.b(rectF);
                float translationY = p18Var.getTranslationY() + oh8Var.G0.getTranslationY() + p18Var.getTop() + r3.getTop();
                float f = rectF.left;
                a28 a28Var = oh8Var.Z0;
                rectF.set(pm.V1(f, a28Var.getLeft(), oh8Var.i1), pm.V1(rectF.top + translationY, a28Var.getTop() - a28Var.getTranslationY(), oh8Var.i1), pm.V1(rectF.right, a28Var.getRight(), oh8Var.i1), pm.V1(translationY + rectF.bottom, a28Var.getBottom() - a28Var.getTranslationY(), oh8Var.i1));
                float M = pm.M(pm.Y1(oh8Var.i1, 32, 16));
                Paint paint2 = oh8Var.h1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * oh8Var.i1));
                canvas.drawRoundRect(rectF, M, M, paint2);
                paint2.setAlpha(alpha);
                canvas.drawRoundRect(rectF, M, M, paint);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                oh8 oh8Var = this.b;
                LinearLayout linearLayout = oh8Var.b1;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = pm.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - pm.M(12.0f)) - oh8Var.d1.getMeasuredWidth();
                    int measuredWidth = linearLayout.getMeasuredWidth();
                    int left = linearLayout.getLeft();
                    if (left + measuredWidth > width) {
                        left = width - measuredWidth;
                    }
                    if (left >= M) {
                        M = left;
                    }
                    if (M != linearLayout.getLeft()) {
                        linearLayout.layout(M, linearLayout.getTop(), measuredWidth + M, linearLayout.getBottom());
                        break;
                    }
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - pm.M(52.0f);
                oh8 oh8Var = this.b;
                int measuredWidth2 = (measuredWidth - oh8Var.d1.getMeasuredWidth()) - pm.M(12.0f);
                int M = pm.M(48.0f);
                TextView textView = oh8Var.c1;
                int ceil = M + ((int) Math.ceil(qp8.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) oh8Var.b1.getLayoutParams();
                int M2 = ceil <= measuredWidth2 ? 0 : pm.M(40.0f);
                if (marginLayoutParams.topMargin != M2) {
                    marginLayoutParams.topMargin = M2;
                    super.onMeasure(i, i2);
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (motionEvent.getActionMasked() == 0) {
                    oh8 oh8Var = this.b;
                    if (oh8Var.j1) {
                        oh8Var.v0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
