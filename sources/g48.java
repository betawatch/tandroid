// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class g48 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kjb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g48(kjb kjbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = kjbVar;
                super(context);
                break;
            default:
                this.b = kjbVar;
                setWillNotDraw(false);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.Q1) {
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
                kjb kjbVar = this.b;
                Paint paint = kjbVar.R0;
                f38 f38Var = kjbVar.L0;
                paint.setAlpha((int) ((1.0f - kjbVar.T0) * f38Var.getAlpha() * 20.0f));
                RectF rectF = bm.P;
                f38Var.b(rectF);
                float translationY = f38Var.getTranslationY() + kjbVar.t0.getTranslationY() + f38Var.getTop() + r3.getTop();
                float f = rectF.left;
                q38 q38Var = kjbVar.M0;
                rectF.set(bm.U1(f, q38Var.getLeft(), kjbVar.T0), bm.U1(rectF.top + translationY, q38Var.getTop() - q38Var.getTranslationY(), kjbVar.T0), bm.U1(rectF.right, q38Var.getRight(), kjbVar.T0), bm.U1(translationY + rectF.bottom, q38Var.getBottom() - q38Var.getTranslationY(), kjbVar.T0));
                float M = bm.M(bm.X1(kjbVar.T0, 32, 16));
                Paint paint2 = kjbVar.S0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * kjbVar.T0));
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
                    kjb kjbVar = this.b;
                    if (kjbVar.U0) {
                        kjbVar.J0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
