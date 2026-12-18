// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rb8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vsb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb8(vsb vsbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = vsbVar;
                super(context);
                break;
            default:
                this.b = vsbVar;
                setWillNotDraw(false);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (this.b.U1) {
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
                vsb vsbVar = this.b;
                Paint paint = vsbVar.V0;
                pa8 pa8Var = vsbVar.P0;
                paint.setAlpha((int) ((1.0f - vsbVar.X0) * pa8Var.getAlpha() * 20.0f));
                RectF rectF = cm.P;
                pa8Var.b(rectF);
                float translationY = pa8Var.getTranslationY() + vsbVar.x0.getTranslationY() + pa8Var.getTop() + r3.getTop();
                float f = rectF.left;
                bb8 bb8Var = vsbVar.Q0;
                rectF.set(cm.U1(f, bb8Var.getLeft(), vsbVar.X0), cm.U1(rectF.top + translationY, bb8Var.getTop() - bb8Var.getTranslationY(), vsbVar.X0), cm.U1(rectF.right, bb8Var.getRight(), vsbVar.X0), cm.U1(translationY + rectF.bottom, bb8Var.getBottom() - bb8Var.getTranslationY(), vsbVar.X0));
                float M = cm.M(cm.X1(vsbVar.X0, 32, 16));
                Paint paint2 = vsbVar.W0;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (alpha * vsbVar.X0));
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
                    vsb vsbVar = this.b;
                    if (vsbVar.Y0) {
                        vsbVar.J0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
