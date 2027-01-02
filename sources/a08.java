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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class a08 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j8b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a08(j8b j8bVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = j8bVar;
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
                j8b j8bVar = this.b;
                Paint paint = j8bVar.X0;
                zy7 zy7Var = j8bVar.P0;
                paint.setAlpha((int) ((1.0f - j8bVar.Z0) * zy7Var.getAlpha() * 20.0f));
                RectF rectF = pm.P;
                zy7Var.b(rectF);
                float translationY = zy7Var.getTranslationY() + j8bVar.x0.getTranslationY() + zy7Var.getTop() + r3.getTop();
                float f = rectF.left;
                kz7 kz7Var = j8bVar.Q0;
                rectF.set(pm.V1(f, kz7Var.getLeft(), j8bVar.Z0), pm.V1(rectF.top + translationY, kz7Var.getTop() - kz7Var.getTranslationY(), j8bVar.Z0), pm.V1(rectF.right, kz7Var.getRight(), j8bVar.Z0), pm.V1(translationY + rectF.bottom, kz7Var.getBottom() - kz7Var.getTranslationY(), j8bVar.Z0));
                float M = pm.M(pm.Y1(j8bVar.Z0, 32, 16));
                Paint paint2 = j8bVar.Y0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * j8bVar.Z0));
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
                j8b j8bVar = this.b;
                LinearLayout linearLayout = j8bVar.S0;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = pm.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - pm.M(12.0f)) - j8bVar.U0.getMeasuredWidth();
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
                j8b j8bVar = this.b;
                int measuredWidth2 = (measuredWidth - j8bVar.U0.getMeasuredWidth()) - pm.M(12.0f);
                int M = pm.M(48.0f);
                TextView textView = j8bVar.T0;
                int ceil = M + ((int) Math.ceil(qm8.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) j8bVar.S0.getLayoutParams();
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
                    j8b j8bVar = this.b;
                    if (j8bVar.a1) {
                        j8bVar.J0(false);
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
    public /* synthetic */ a08(j8b j8bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = j8bVar;
    }
}
