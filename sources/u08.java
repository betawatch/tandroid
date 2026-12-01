// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u08 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yfb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u08(yfb yfbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = yfbVar;
                super(context);
                break;
            default:
                this.b = yfbVar;
                setWillNotDraw(false);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.g2) {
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
                yfb yfbVar = this.b;
                Paint paint = yfbVar.h1;
                uz7 uz7Var = yfbVar.b1;
                paint.setAlpha((int) ((1.0f - yfbVar.j1) * uz7Var.getAlpha() * 20.0f));
                RectF rectF = gl.P;
                uz7Var.b(rectF);
                float translationY = uz7Var.getTranslationY() + yfbVar.J0.getTranslationY() + uz7Var.getTop() + r3.getTop();
                float f = rectF.left;
                f08 f08Var = yfbVar.c1;
                rectF.set(gl.S1(f, f08Var.getLeft(), yfbVar.j1), gl.S1(rectF.top + translationY, f08Var.getTop() - f08Var.getTranslationY(), yfbVar.j1), gl.S1(rectF.right, f08Var.getRight(), yfbVar.j1), gl.S1(translationY + rectF.bottom, f08Var.getBottom() - f08Var.getTranslationY(), yfbVar.j1));
                float M = gl.M(gl.V1(yfbVar.j1, 32, 16));
                Paint paint2 = yfbVar.i1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * yfbVar.j1));
                canvas.drawRoundRect(rectF, M, M, paint2);
                paint2.setAlpha(alpha);
                canvas.drawRoundRect(rectF, M, M, paint);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                if (motionEvent.getActionMasked() == 0) {
                    yfb yfbVar = this.b;
                    if (yfbVar.k1) {
                        yfbVar.O0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
