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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class hc8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ytb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc8(ytb ytbVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = ytbVar;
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
                ytb ytbVar = this.b;
                Paint paint = ytbVar.X0;
                fb8 fb8Var = ytbVar.P0;
                paint.setAlpha((int) ((1.0f - ytbVar.Z0) * fb8Var.getAlpha() * 20.0f));
                RectF rectF = cn.P;
                fb8Var.b(rectF);
                float translationY = fb8Var.getTranslationY() + ytbVar.x0.getTranslationY() + fb8Var.getTop() + r3.getTop();
                float f = rectF.left;
                qb8 qb8Var = ytbVar.Q0;
                rectF.set(cn.V1(f, qb8Var.getLeft(), ytbVar.Z0), cn.V1(rectF.top + translationY, qb8Var.getTop() - qb8Var.getTranslationY(), ytbVar.Z0), cn.V1(rectF.right, qb8Var.getRight(), ytbVar.Z0), cn.V1(translationY + rectF.bottom, qb8Var.getBottom() - qb8Var.getTranslationY(), ytbVar.Z0));
                float M = cn.M(cn.Y1(ytbVar.Z0, 32, 16));
                Paint paint2 = ytbVar.Y0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * ytbVar.Z0));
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
                ytb ytbVar = this.b;
                LinearLayout linearLayout = ytbVar.S0;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = cn.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - cn.M(12.0f)) - ytbVar.U0.getMeasuredWidth();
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
                ytb ytbVar = this.b;
                int measuredWidth2 = (measuredWidth - ytbVar.U0.getMeasuredWidth()) - cn.M(12.0f);
                int M = cn.M(48.0f);
                TextView textView = ytbVar.T0;
                int ceil = M + ((int) Math.ceil(k09.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ytbVar.S0.getLayoutParams();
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
                    ytb ytbVar = this.b;
                    if (ytbVar.a1) {
                        ytbVar.J0(false);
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
    public /* synthetic */ hc8(ytb ytbVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ytbVar;
    }
}
