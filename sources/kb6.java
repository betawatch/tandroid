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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kb6 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bs8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb6(bs8 bs8Var, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = bs8Var;
                super(context);
                setWillNotDraw(false);
                break;
            default:
                this.b = bs8Var;
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                bs8 bs8Var = this.b;
                Paint paint = bs8Var.g1;
                ab8 ab8Var = bs8Var.Y0;
                paint.setAlpha((int) ((1.0f - bs8Var.i1) * ab8Var.getAlpha() * 102.0f));
                RectF rectF = an.P;
                ab8Var.b(rectF);
                float translationY = ab8Var.getTranslationY() + bs8Var.G0.getTranslationY() + ab8Var.getTop() + r3.getTop();
                float f = rectF.left;
                lb8 lb8Var = bs8Var.Z0;
                rectF.set(an.V1(f, lb8Var.getLeft(), bs8Var.i1), an.V1(rectF.top + translationY, lb8Var.getTop() - lb8Var.getTranslationY(), bs8Var.i1), an.V1(rectF.right, lb8Var.getRight(), bs8Var.i1), an.V1(translationY + rectF.bottom, lb8Var.getBottom() - lb8Var.getTranslationY(), bs8Var.i1));
                float M = an.M(an.Y1(bs8Var.i1, 32, 16));
                Paint paint2 = bs8Var.h1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * bs8Var.i1));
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
                bs8 bs8Var = this.b;
                LinearLayout linearLayout = bs8Var.b1;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = an.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - an.M(12.0f)) - bs8Var.d1.getMeasuredWidth();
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
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - an.M(52.0f);
                bs8 bs8Var = this.b;
                int measuredWidth2 = (measuredWidth - bs8Var.d1.getMeasuredWidth()) - an.M(12.0f);
                int M = an.M(48.0f);
                TextView textView = bs8Var.c1;
                int ceil = M + ((int) Math.ceil(g09.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bs8Var.b1.getLayoutParams();
                int M2 = ceil <= measuredWidth2 ? 0 : an.M(40.0f);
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
                    bs8 bs8Var = this.b;
                    if (bs8Var.j1) {
                        bs8Var.w0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
