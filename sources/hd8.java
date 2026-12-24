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
/* loaded from: classes3.dex */
public final class hd8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xub b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd8(xub xubVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = xubVar;
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.W1) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                xub xubVar = this.b;
                Paint paint = xubVar.X0;
                ec8 ec8Var = xubVar.P0;
                paint.setAlpha((int) ((1.0f - xubVar.Z0) * ec8Var.getAlpha() * 20.0f));
                RectF rectF = cn.P;
                ec8Var.b(rectF);
                float translationY = ec8Var.getTranslationY() + xubVar.x0.getTranslationY() + ec8Var.getTop() + r3.getTop();
                float f = rectF.left;
                pc8 pc8Var = xubVar.Q0;
                rectF.set(cn.V1(f, pc8Var.getLeft(), xubVar.Z0), cn.V1(rectF.top + translationY, pc8Var.getTop() - pc8Var.getTranslationY(), xubVar.Z0), cn.V1(rectF.right, pc8Var.getRight(), xubVar.Z0), cn.V1(translationY + rectF.bottom, pc8Var.getBottom() - pc8Var.getTranslationY(), xubVar.Z0));
                float M = cn.M(cn.Y1(xubVar.Z0, 32, 16));
                Paint paint2 = xubVar.Y0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * xubVar.Z0));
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
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                xub xubVar = this.b;
                LinearLayout linearLayout = xubVar.S0;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = cn.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - cn.M(12.0f)) - xubVar.U0.getMeasuredWidth();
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
            case 2:
                super.onMeasure(i, i2);
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - cn.M(52.0f);
                xub xubVar = this.b;
                int measuredWidth2 = (measuredWidth - xubVar.U0.getMeasuredWidth()) - cn.M(12.0f);
                int M = cn.M(48.0f);
                TextView textView = xubVar.T0;
                int ceil = M + ((int) Math.ceil(j19.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xubVar.S0.getLayoutParams();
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
            case 0:
                if (motionEvent.getActionMasked() == 0) {
                    xub xubVar = this.b;
                    if (xubVar.a1) {
                        xubVar.J0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hd8(xub xubVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = xubVar;
    }
}
