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
/* loaded from: classes3.dex */
public final class cc8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rtb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc8(rtb rtbVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = rtbVar;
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
                rtb rtbVar = this.b;
                Paint paint = rtbVar.X0;
                ab8 ab8Var = rtbVar.P0;
                paint.setAlpha((int) ((1.0f - rtbVar.Z0) * ab8Var.getAlpha() * 20.0f));
                RectF rectF = an.P;
                ab8Var.b(rectF);
                float translationY = ab8Var.getTranslationY() + rtbVar.x0.getTranslationY() + ab8Var.getTop() + r3.getTop();
                float f = rectF.left;
                lb8 lb8Var = rtbVar.Q0;
                rectF.set(an.V1(f, lb8Var.getLeft(), rtbVar.Z0), an.V1(rectF.top + translationY, lb8Var.getTop() - lb8Var.getTranslationY(), rtbVar.Z0), an.V1(rectF.right, lb8Var.getRight(), rtbVar.Z0), an.V1(translationY + rectF.bottom, lb8Var.getBottom() - lb8Var.getTranslationY(), rtbVar.Z0));
                float M = an.M(an.Y1(rtbVar.Z0, 32, 16));
                Paint paint2 = rtbVar.Y0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * rtbVar.Z0));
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
                rtb rtbVar = this.b;
                LinearLayout linearLayout = rtbVar.S0;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = an.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - an.M(12.0f)) - rtbVar.U0.getMeasuredWidth();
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
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - an.M(52.0f);
                rtb rtbVar = this.b;
                int measuredWidth2 = (measuredWidth - rtbVar.U0.getMeasuredWidth()) - an.M(12.0f);
                int M = an.M(48.0f);
                TextView textView = rtbVar.T0;
                int ceil = M + ((int) Math.ceil(g09.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) rtbVar.S0.getLayoutParams();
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
            case 0:
                if (motionEvent.getActionMasked() == 0) {
                    rtb rtbVar = this.b;
                    if (rtbVar.a1) {
                        rtbVar.J0(false);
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
    public /* synthetic */ cc8(rtb rtbVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = rtbVar;
    }
}
