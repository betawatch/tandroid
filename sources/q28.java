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
/* loaded from: classes3.dex */
public final class q28 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sdb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q28(sdb sdbVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = sdbVar;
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
                sdb sdbVar = this.b;
                Paint paint = sdbVar.X0;
                p18 p18Var = sdbVar.P0;
                paint.setAlpha((int) ((1.0f - sdbVar.Z0) * p18Var.getAlpha() * 20.0f));
                RectF rectF = pm.P;
                p18Var.b(rectF);
                float translationY = p18Var.getTranslationY() + sdbVar.x0.getTranslationY() + p18Var.getTop() + r3.getTop();
                float f = rectF.left;
                a28 a28Var = sdbVar.Q0;
                rectF.set(pm.V1(f, a28Var.getLeft(), sdbVar.Z0), pm.V1(rectF.top + translationY, a28Var.getTop() - a28Var.getTranslationY(), sdbVar.Z0), pm.V1(rectF.right, a28Var.getRight(), sdbVar.Z0), pm.V1(translationY + rectF.bottom, a28Var.getBottom() - a28Var.getTranslationY(), sdbVar.Z0));
                float M = pm.M(pm.Y1(sdbVar.Z0, 32, 16));
                Paint paint2 = sdbVar.Y0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * sdbVar.Z0));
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
                sdb sdbVar = this.b;
                LinearLayout linearLayout = sdbVar.S0;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = pm.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - pm.M(12.0f)) - sdbVar.U0.getMeasuredWidth();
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
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - pm.M(52.0f);
                sdb sdbVar = this.b;
                int measuredWidth2 = (measuredWidth - sdbVar.U0.getMeasuredWidth()) - pm.M(12.0f);
                int M = pm.M(48.0f);
                TextView textView = sdbVar.T0;
                int ceil = M + ((int) Math.ceil(qp8.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) sdbVar.S0.getLayoutParams();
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
            case 0:
                if (motionEvent.getActionMasked() == 0) {
                    sdb sdbVar = this.b;
                    if (sdbVar.a1) {
                        sdbVar.J0(false);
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
    public /* synthetic */ q28(sdb sdbVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = sdbVar;
    }
}
