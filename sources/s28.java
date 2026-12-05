// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class s28 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fib b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s28(fib fibVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = fibVar;
                super(context);
                break;
            default:
                this.b = fibVar;
                setWillNotDraw(false);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.k2) {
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
                fib fibVar = this.b;
                Paint paint = fibVar.l1;
                s18 s18Var = fibVar.f1;
                paint.setAlpha((int) ((1.0f - fibVar.n1) * s18Var.getAlpha() * 20.0f));
                RectF rectF = pl.P;
                s18Var.b(rectF);
                float translationY = s18Var.getTranslationY() + fibVar.N0.getTranslationY() + s18Var.getTop() + r3.getTop();
                float f = rectF.left;
                d28 d28Var = fibVar.g1;
                rectF.set(pl.T1(f, d28Var.getLeft(), fibVar.n1), pl.T1(rectF.top + translationY, d28Var.getTop() - d28Var.getTranslationY(), fibVar.n1), pl.T1(rectF.right, d28Var.getRight(), fibVar.n1), pl.T1(translationY + rectF.bottom, d28Var.getBottom() - d28Var.getTranslationY(), fibVar.n1));
                float M = pl.M(pl.W1(fibVar.n1, 32, 16));
                Paint paint2 = fibVar.m1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * fibVar.n1));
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
                    fib fibVar = this.b;
                    if (fibVar.o1) {
                        fibVar.Q0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
