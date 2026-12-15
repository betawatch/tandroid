// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d58 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dlb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d58(dlb dlbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = dlbVar;
                super(context);
                break;
            default:
                this.b = dlbVar;
                setWillNotDraw(false);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.R1) {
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
                dlb dlbVar = this.b;
                Paint paint = dlbVar.S0;
                c48 c48Var = dlbVar.M0;
                paint.setAlpha((int) ((1.0f - dlbVar.U0) * c48Var.getAlpha() * 20.0f));
                RectF rectF = bm.P;
                c48Var.b(rectF);
                float translationY = c48Var.getTranslationY() + dlbVar.u0.getTranslationY() + c48Var.getTop() + r3.getTop();
                float f = rectF.left;
                o48 o48Var = dlbVar.N0;
                rectF.set(bm.U1(f, o48Var.getLeft(), dlbVar.U0), bm.U1(rectF.top + translationY, o48Var.getTop() - o48Var.getTranslationY(), dlbVar.U0), bm.U1(rectF.right, o48Var.getRight(), dlbVar.U0), bm.U1(translationY + rectF.bottom, o48Var.getBottom() - o48Var.getTranslationY(), dlbVar.U0));
                float M = bm.M(bm.X1(dlbVar.U0, 32, 16));
                Paint paint2 = dlbVar.T0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * dlbVar.U0));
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
                    dlb dlbVar = this.b;
                    if (dlbVar.V0) {
                        dlbVar.J0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
