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
/* loaded from: classes2.dex */
public final class mb6 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bt8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb6(bt8 bt8Var, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = bt8Var;
                super(context);
                setWillNotDraw(false);
                break;
            default:
                this.b = bt8Var;
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                bt8 bt8Var = this.b;
                Paint paint = bt8Var.g1;
                ac8 ac8Var = bt8Var.Y0;
                paint.setAlpha((int) ((1.0f - bt8Var.i1) * ac8Var.getAlpha() * 102.0f));
                RectF rectF = an.P;
                ac8Var.b(rectF);
                float translationY = ac8Var.getTranslationY() + bt8Var.G0.getTranslationY() + ac8Var.getTop() + r3.getTop();
                float f = rectF.left;
                lc8 lc8Var = bt8Var.Z0;
                rectF.set(an.V1(f, lc8Var.getLeft(), bt8Var.i1), an.V1(rectF.top + translationY, lc8Var.getTop() - lc8Var.getTranslationY(), bt8Var.i1), an.V1(rectF.right, lc8Var.getRight(), bt8Var.i1), an.V1(translationY + rectF.bottom, lc8Var.getBottom() - lc8Var.getTranslationY(), bt8Var.i1));
                float M = an.M(an.Y1(bt8Var.i1, 32, 16));
                Paint paint2 = bt8Var.h1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * bt8Var.i1));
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
                bt8 bt8Var = this.b;
                LinearLayout linearLayout = bt8Var.b1;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = an.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - an.M(12.0f)) - bt8Var.d1.getMeasuredWidth();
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
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - an.M(52.0f);
                bt8 bt8Var = this.b;
                int measuredWidth2 = (measuredWidth - bt8Var.d1.getMeasuredWidth()) - an.M(12.0f);
                int M = an.M(48.0f);
                TextView textView = bt8Var.c1;
                int ceil = M + ((int) Math.ceil(g19.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bt8Var.b1.getLayoutParams();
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
            case 1:
                if (motionEvent.getActionMasked() == 0) {
                    bt8 bt8Var = this.b;
                    if (bt8Var.j1) {
                        bt8Var.w0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
