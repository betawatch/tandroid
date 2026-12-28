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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class i58 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bjb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i58(bjb bjbVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = bjbVar;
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
                bjb bjbVar = this.b;
                Paint paint = bjbVar.X0;
                g48 g48Var = bjbVar.P0;
                paint.setAlpha((int) ((1.0f - bjbVar.Z0) * g48Var.getAlpha() * 20.0f));
                RectF rectF = nm.P;
                g48Var.b(rectF);
                float translationY = g48Var.getTranslationY() + bjbVar.x0.getTranslationY() + g48Var.getTop() + r3.getTop();
                float f = rectF.left;
                r48 r48Var = bjbVar.Q0;
                rectF.set(nm.V1(f, r48Var.getLeft(), bjbVar.Z0), nm.V1(rectF.top + translationY, r48Var.getTop() - r48Var.getTranslationY(), bjbVar.Z0), nm.V1(rectF.right, r48Var.getRight(), bjbVar.Z0), nm.V1(translationY + rectF.bottom, r48Var.getBottom() - r48Var.getTranslationY(), bjbVar.Z0));
                float M = nm.M(nm.Y1(bjbVar.Z0, 32, 16));
                Paint paint2 = bjbVar.Y0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * bjbVar.Z0));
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
                bjb bjbVar = this.b;
                LinearLayout linearLayout = bjbVar.S0;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = nm.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - nm.M(12.0f)) - bjbVar.U0.getMeasuredWidth();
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
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - nm.M(52.0f);
                bjb bjbVar = this.b;
                int measuredWidth2 = (measuredWidth - bjbVar.U0.getMeasuredWidth()) - nm.M(12.0f);
                int M = nm.M(48.0f);
                TextView textView = bjbVar.T0;
                int ceil = M + ((int) Math.ceil(vs8.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bjbVar.S0.getLayoutParams();
                int M2 = ceil <= measuredWidth2 ? 0 : nm.M(40.0f);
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
                    bjb bjbVar = this.b;
                    if (bjbVar.a1) {
                        bjbVar.J0(false);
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
    public /* synthetic */ i58(bjb bjbVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = bjbVar;
    }
}
