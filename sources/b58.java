// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class b58 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ blb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b58(blb blbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = blbVar;
                super(context);
                break;
            default:
                this.b = blbVar;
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
                blb blbVar = this.b;
                Paint paint = blbVar.S0;
                a48 a48Var = blbVar.M0;
                paint.setAlpha((int) ((1.0f - blbVar.U0) * a48Var.getAlpha() * 20.0f));
                RectF rectF = bm.P;
                a48Var.b(rectF);
                float translationY = a48Var.getTranslationY() + blbVar.u0.getTranslationY() + a48Var.getTop() + r3.getTop();
                float f = rectF.left;
                m48 m48Var = blbVar.N0;
                rectF.set(bm.U1(f, m48Var.getLeft(), blbVar.U0), bm.U1(rectF.top + translationY, m48Var.getTop() - m48Var.getTranslationY(), blbVar.U0), bm.U1(rectF.right, m48Var.getRight(), blbVar.U0), bm.U1(translationY + rectF.bottom, m48Var.getBottom() - m48Var.getTranslationY(), blbVar.U0));
                float M = bm.M(bm.X1(blbVar.U0, 32, 16));
                Paint paint2 = blbVar.T0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * blbVar.U0));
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
                    blb blbVar = this.b;
                    if (blbVar.V0) {
                        blbVar.J0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
