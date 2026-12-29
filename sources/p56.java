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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p56 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p56(jm8 jm8Var, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = jm8Var;
                super(context);
                setWillNotDraw(false);
                break;
            default:
                this.b = jm8Var;
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                jm8 jm8Var = this.b;
                Paint paint = jm8Var.g1;
                z58 z58Var = jm8Var.Y0;
                paint.setAlpha((int) ((1.0f - jm8Var.i1) * z58Var.getAlpha() * 102.0f));
                RectF rectF = nm.P;
                z58Var.b(rectF);
                float translationY = z58Var.getTranslationY() + jm8Var.G0.getTranslationY() + z58Var.getTop() + r3.getTop();
                float f = rectF.left;
                k68 k68Var = jm8Var.Z0;
                rectF.set(nm.V1(f, k68Var.getLeft(), jm8Var.i1), nm.V1(rectF.top + translationY, k68Var.getTop() - k68Var.getTranslationY(), jm8Var.i1), nm.V1(rectF.right, k68Var.getRight(), jm8Var.i1), nm.V1(translationY + rectF.bottom, k68Var.getBottom() - k68Var.getTranslationY(), jm8Var.i1));
                float M = nm.M(nm.Y1(jm8Var.i1, 32, 16));
                Paint paint2 = jm8Var.h1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * jm8Var.i1));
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
                jm8 jm8Var = this.b;
                LinearLayout linearLayout = jm8Var.b1;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = nm.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - nm.M(12.0f)) - jm8Var.d1.getMeasuredWidth();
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
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - nm.M(52.0f);
                jm8 jm8Var = this.b;
                int measuredWidth2 = (measuredWidth - jm8Var.d1.getMeasuredWidth()) - nm.M(12.0f);
                int M = nm.M(48.0f);
                TextView textView = jm8Var.c1;
                int ceil = M + ((int) Math.ceil(nu8.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jm8Var.b1.getLayoutParams();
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
            case 1:
                if (motionEvent.getActionMasked() == 0) {
                    jm8 jm8Var = this.b;
                    if (jm8Var.j1) {
                        jm8Var.v0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
