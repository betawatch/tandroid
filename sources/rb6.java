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
/* loaded from: classes2.dex */
public final class rb6 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb6(fs8 fs8Var, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = fs8Var;
                super(context);
                setWillNotDraw(false);
                break;
            default:
                this.b = fs8Var;
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                fs8 fs8Var = this.b;
                Paint paint = fs8Var.g1;
                fb8 fb8Var = fs8Var.Y0;
                paint.setAlpha((int) ((1.0f - fs8Var.i1) * fb8Var.getAlpha() * 102.0f));
                RectF rectF = cn.P;
                fb8Var.b(rectF);
                float translationY = fb8Var.getTranslationY() + fs8Var.G0.getTranslationY() + fb8Var.getTop() + r3.getTop();
                float f = rectF.left;
                qb8 qb8Var = fs8Var.Z0;
                rectF.set(cn.V1(f, qb8Var.getLeft(), fs8Var.i1), cn.V1(rectF.top + translationY, qb8Var.getTop() - qb8Var.getTranslationY(), fs8Var.i1), cn.V1(rectF.right, qb8Var.getRight(), fs8Var.i1), cn.V1(translationY + rectF.bottom, qb8Var.getBottom() - qb8Var.getTranslationY(), fs8Var.i1));
                float M = cn.M(cn.Y1(fs8Var.i1, 32, 16));
                Paint paint2 = fs8Var.h1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * fs8Var.i1));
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
                fs8 fs8Var = this.b;
                LinearLayout linearLayout = fs8Var.b1;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = cn.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - cn.M(12.0f)) - fs8Var.d1.getMeasuredWidth();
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
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - cn.M(52.0f);
                fs8 fs8Var = this.b;
                int measuredWidth2 = (measuredWidth - fs8Var.d1.getMeasuredWidth()) - cn.M(12.0f);
                int M = cn.M(48.0f);
                TextView textView = fs8Var.c1;
                int ceil = M + ((int) Math.ceil(k09.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fs8Var.b1.getLayoutParams();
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
            case 1:
                if (motionEvent.getActionMasked() == 0) {
                    fs8 fs8Var = this.b;
                    if (fs8Var.j1) {
                        fs8Var.w0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
