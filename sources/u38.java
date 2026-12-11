// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class u38 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fjb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u38(fjb fjbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = fjbVar;
                super(context);
                break;
            default:
                this.b = fjbVar;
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
                fjb fjbVar = this.b;
                Paint paint = fjbVar.R0;
                t28 t28Var = fjbVar.L0;
                paint.setAlpha((int) ((1.0f - fjbVar.T0) * t28Var.getAlpha() * 20.0f));
                RectF rectF = am.P;
                t28Var.b(rectF);
                float translationY = t28Var.getTranslationY() + fjbVar.t0.getTranslationY() + t28Var.getTop() + r3.getTop();
                float f = rectF.left;
                e38 e38Var = fjbVar.M0;
                rectF.set(am.U1(f, e38Var.getLeft(), fjbVar.T0), am.U1(rectF.top + translationY, e38Var.getTop() - e38Var.getTranslationY(), fjbVar.T0), am.U1(rectF.right, e38Var.getRight(), fjbVar.T0), am.U1(translationY + rectF.bottom, e38Var.getBottom() - e38Var.getTranslationY(), fjbVar.T0));
                float M = am.M(am.X1(fjbVar.T0, 32, 16));
                Paint paint2 = fjbVar.S0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * fjbVar.T0));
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
                    fjb fjbVar = this.b;
                    if (fjbVar.U0) {
                        fjbVar.J0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
