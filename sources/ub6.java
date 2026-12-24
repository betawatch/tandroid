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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ub6 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ft8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub6(ft8 ft8Var, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = ft8Var;
                super(context);
                setWillNotDraw(false);
                break;
            default:
                this.b = ft8Var;
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                ft8 ft8Var = this.b;
                Paint paint = ft8Var.g1;
                ec8 ec8Var = ft8Var.Y0;
                paint.setAlpha((int) ((1.0f - ft8Var.i1) * ec8Var.getAlpha() * 102.0f));
                RectF rectF = cn.P;
                ec8Var.b(rectF);
                float translationY = ec8Var.getTranslationY() + ft8Var.G0.getTranslationY() + ec8Var.getTop() + r3.getTop();
                float f = rectF.left;
                pc8 pc8Var = ft8Var.Z0;
                rectF.set(cn.V1(f, pc8Var.getLeft(), ft8Var.i1), cn.V1(rectF.top + translationY, pc8Var.getTop() - pc8Var.getTranslationY(), ft8Var.i1), cn.V1(rectF.right, pc8Var.getRight(), ft8Var.i1), cn.V1(translationY + rectF.bottom, pc8Var.getBottom() - pc8Var.getTranslationY(), ft8Var.i1));
                float M = cn.M(cn.Y1(ft8Var.i1, 32, 16));
                Paint paint2 = ft8Var.h1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * ft8Var.i1));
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
                ft8 ft8Var = this.b;
                LinearLayout linearLayout = ft8Var.b1;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = cn.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - cn.M(12.0f)) - ft8Var.d1.getMeasuredWidth();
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
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - cn.M(52.0f);
                ft8 ft8Var = this.b;
                int measuredWidth2 = (measuredWidth - ft8Var.d1.getMeasuredWidth()) - cn.M(12.0f);
                int M = cn.M(48.0f);
                TextView textView = ft8Var.c1;
                int ceil = M + ((int) Math.ceil(j19.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ft8Var.b1.getLayoutParams();
                int M2 = ceil <= measuredWidth2 ? 0 : cn.M(40.0f);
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
                    ft8 ft8Var = this.b;
                    if (ft8Var.j1) {
                        ft8Var.v0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
