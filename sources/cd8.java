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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class cd8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qub b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd8(qub qubVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = qubVar;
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
                qub qubVar = this.b;
                Paint paint = qubVar.X0;
                ac8 ac8Var = qubVar.P0;
                paint.setAlpha((int) ((1.0f - qubVar.Z0) * ac8Var.getAlpha() * 20.0f));
                RectF rectF = an.P;
                ac8Var.b(rectF);
                float translationY = ac8Var.getTranslationY() + qubVar.x0.getTranslationY() + ac8Var.getTop() + r3.getTop();
                float f = rectF.left;
                lc8 lc8Var = qubVar.Q0;
                rectF.set(an.V1(f, lc8Var.getLeft(), qubVar.Z0), an.V1(rectF.top + translationY, lc8Var.getTop() - lc8Var.getTranslationY(), qubVar.Z0), an.V1(rectF.right, lc8Var.getRight(), qubVar.Z0), an.V1(translationY + rectF.bottom, lc8Var.getBottom() - lc8Var.getTranslationY(), qubVar.Z0));
                float M = an.M(an.Y1(qubVar.Z0, 32, 16));
                Paint paint2 = qubVar.Y0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * qubVar.Z0));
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
                qub qubVar = this.b;
                LinearLayout linearLayout = qubVar.S0;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = an.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - an.M(12.0f)) - qubVar.U0.getMeasuredWidth();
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
                qub qubVar = this.b;
                int measuredWidth2 = (measuredWidth - qubVar.U0.getMeasuredWidth()) - an.M(12.0f);
                int M = an.M(48.0f);
                TextView textView = qubVar.T0;
                int ceil = M + ((int) Math.ceil(g19.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qubVar.S0.getLayoutParams();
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
                    qub qubVar = this.b;
                    if (qubVar.a1) {
                        qubVar.J0(false);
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
    public /* synthetic */ cd8(qub qubVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = qubVar;
    }
}
