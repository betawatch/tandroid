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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class u68 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bnb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u68(bnb bnbVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = bnbVar;
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.T1) {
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
                bnb bnbVar = this.b;
                Paint paint = bnbVar.U0;
                r58 r58Var = bnbVar.M0;
                paint.setAlpha((int) ((1.0f - bnbVar.W0) * r58Var.getAlpha() * 20.0f));
                RectF rectF = bm.P;
                r58Var.b(rectF);
                float translationY = r58Var.getTranslationY() + bnbVar.u0.getTranslationY() + r58Var.getTop() + r3.getTop();
                float f = rectF.left;
                d68 d68Var = bnbVar.N0;
                rectF.set(bm.V1(f, d68Var.getLeft(), bnbVar.W0), bm.V1(rectF.top + translationY, d68Var.getTop() - d68Var.getTranslationY(), bnbVar.W0), bm.V1(rectF.right, d68Var.getRight(), bnbVar.W0), bm.V1(translationY + rectF.bottom, d68Var.getBottom() - d68Var.getTranslationY(), bnbVar.W0));
                float M = bm.M(bm.Y1(bnbVar.W0, 32, 16));
                Paint paint2 = bnbVar.V0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * bnbVar.W0));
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
                bnb bnbVar = this.b;
                LinearLayout linearLayout = bnbVar.P0;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = bm.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - bm.M(12.0f)) - bnbVar.R0.getMeasuredWidth();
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
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - bm.M(52.0f);
                bnb bnbVar = this.b;
                int measuredWidth2 = (measuredWidth - bnbVar.R0.getMeasuredWidth()) - bm.M(12.0f);
                int M = bm.M(48.0f);
                TextView textView = bnbVar.Q0;
                int ceil = M + ((int) Math.ceil(vu8.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bnbVar.P0.getLayoutParams();
                int M2 = ceil <= measuredWidth2 ? 0 : bm.M(40.0f);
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
                    bnb bnbVar = this.b;
                    if (bnbVar.X0) {
                        bnbVar.J0(false);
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
    public /* synthetic */ u68(bnb bnbVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = bnbVar;
    }
}
