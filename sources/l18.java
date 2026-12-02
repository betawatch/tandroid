// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class l18 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sgb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l18(sgb sgbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = sgbVar;
                super(context);
                break;
            default:
                this.b = sgbVar;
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
                sgb sgbVar = this.b;
                Paint paint = sgbVar.l1;
                l08 l08Var = sgbVar.f1;
                paint.setAlpha((int) ((1.0f - sgbVar.n1) * l08Var.getAlpha() * 20.0f));
                RectF rectF = ol.P;
                l08Var.b(rectF);
                float translationY = l08Var.getTranslationY() + sgbVar.N0.getTranslationY() + l08Var.getTop() + r3.getTop();
                float f = rectF.left;
                w08 w08Var = sgbVar.g1;
                rectF.set(ol.S1(f, w08Var.getLeft(), sgbVar.n1), ol.S1(rectF.top + translationY, w08Var.getTop() - w08Var.getTranslationY(), sgbVar.n1), ol.S1(rectF.right, w08Var.getRight(), sgbVar.n1), ol.S1(translationY + rectF.bottom, w08Var.getBottom() - w08Var.getTranslationY(), sgbVar.n1));
                float M = ol.M(ol.V1(sgbVar.n1, 32, 16));
                Paint paint2 = sgbVar.m1;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * sgbVar.n1));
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
                    sgb sgbVar = this.b;
                    if (sgbVar.o1) {
                        sgbVar.Q0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
