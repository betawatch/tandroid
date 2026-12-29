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
/* loaded from: classes3.dex */
public final class a78 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wkb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a78(wkb wkbVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = wkbVar;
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
                wkb wkbVar = this.b;
                Paint paint = wkbVar.X0;
                z58 z58Var = wkbVar.P0;
                paint.setAlpha((int) ((1.0f - wkbVar.Z0) * z58Var.getAlpha() * 20.0f));
                RectF rectF = nm.P;
                z58Var.b(rectF);
                float translationY = z58Var.getTranslationY() + wkbVar.x0.getTranslationY() + z58Var.getTop() + r3.getTop();
                float f = rectF.left;
                k68 k68Var = wkbVar.Q0;
                rectF.set(nm.V1(f, k68Var.getLeft(), wkbVar.Z0), nm.V1(rectF.top + translationY, k68Var.getTop() - k68Var.getTranslationY(), wkbVar.Z0), nm.V1(rectF.right, k68Var.getRight(), wkbVar.Z0), nm.V1(translationY + rectF.bottom, k68Var.getBottom() - k68Var.getTranslationY(), wkbVar.Z0));
                float M = nm.M(nm.Y1(wkbVar.Z0, 32, 16));
                Paint paint2 = wkbVar.Y0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * wkbVar.Z0));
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
                wkb wkbVar = this.b;
                LinearLayout linearLayout = wkbVar.S0;
                if (((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).topMargin == 0) {
                    int M = nm.M(52.0f) + getPaddingLeft();
                    int width = ((getWidth() - getPaddingRight()) - nm.M(12.0f)) - wkbVar.U0.getMeasuredWidth();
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
                wkb wkbVar = this.b;
                int measuredWidth2 = (measuredWidth - wkbVar.U0.getMeasuredWidth()) - nm.M(12.0f);
                int M = nm.M(48.0f);
                TextView textView = wkbVar.T0;
                int ceil = M + ((int) Math.ceil(nu8.e(textView, textView.getPaint())));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) wkbVar.S0.getLayoutParams();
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
                    wkb wkbVar = this.b;
                    if (wkbVar.a1) {
                        wkbVar.J0(false);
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
    public /* synthetic */ a78(wkb wkbVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = wkbVar;
    }
}
