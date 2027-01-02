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
/* loaded from: classes2.dex */
public final class b06 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ue8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b06(ue8 ue8Var, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = ue8Var;
                super(context);
                setWillNotDraw(false);
                break;
            default:
                this.b = ue8Var;
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                ue8 ue8Var = this.b;
                Paint paint = ue8Var.g1;
                zy7 zy7Var = ue8Var.Y0;
                paint.setAlpha((int) ((1.0f - ue8Var.i1) * zy7Var.getAlpha() * 102.0f));
                RectF rectF = pm.P;
                zy7Var.b(rectF);
                float translationY = zy7Var.getTranslationY() + ue8Var.G0.getTranslationY() + zy7Var.getTop() + r3.getTop();
                float f = rectF.left;
                kz7 kz7Var = ue8Var.Z0;
                rectF.set(pm.V1(f, kz7Var.getLeft(), ue8Var.i1), pm.V1(rectF.top + translationY, kz7Var.getTop() - kz7Var.getTranslationY(), ue8Var.i1), pm.V1(rectF.right, kz7Var.getRight(), ue8Var.i1), pm.V1(translationY + rectF.bottom, kz7Var.getBottom() - kz7Var.getTranslationY(), ue8Var.i1));
                float M = pm.M(pm.Y1(ue8Var.i1, 32, 16));
                Paint paint2 = ue8Var.h1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * ue8Var.i1));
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
                ue8 ue8Var = this.b;
                LinearLayout linearLayout = ue8Var.b1;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = pm.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - pm.M(12.0f)) - ue8Var.d1.getMeasuredWidth();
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
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - pm.M(52.0f);
                ue8 ue8Var = this.b;
                int measuredWidth2 = (measuredWidth - ue8Var.d1.getMeasuredWidth()) - pm.M(12.0f);
                int M = pm.M(48.0f);
                TextView textView = ue8Var.c1;
                int ceil = M + ((int) Math.ceil(qm8.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ue8Var.b1.getLayoutParams();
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
            case 1:
                if (motionEvent.getActionMasked() == 0) {
                    ue8 ue8Var = this.b;
                    if (ue8Var.j1) {
                        ue8Var.v0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
