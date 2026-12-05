// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class ta6 extends gta {
    public final va6 O0;
    public final Paint P0;
    public za6 Q0;

    public ta6(Context context) {
        super(context);
        this.O0 = new va6(this);
        this.P0 = new Paint(1);
    }

    private int getLinkColor() {
        return mo2.o(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
    }

    @Override // gta, android.view.View
    public void onDraw(Canvas canvas) {
        if (isClickable()) {
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight());
            int linkColor = getLinkColor();
            Paint paint = this.P0;
            paint.setColor(linkColor);
            canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint);
        }
        super.onDraw(canvas);
        if (isClickable() && this.O0.g(canvas)) {
            invalidate();
        }
    }

    @Override // gta, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        va6 va6Var = this.O0;
        if (va6Var != null) {
            if (motionEvent.getAction() == 0) {
                za6 za6Var = new za6(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                za6Var.d(getLinkColor());
                this.Q0 = za6Var;
                va6Var.a(za6Var, null);
                oa6 b = this.Q0.b();
                b.e(null, 0, 0.0f, 0.0f);
                b.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                pl.f3(new e86(this, za6Var, (byte) 4), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                va6Var.e(true);
                if (this.Q0 != null) {
                    performClick();
                }
                this.Q0 = null;
                return true;
            }
            if (motionEvent.getAction() == 3) {
                va6Var.e(true);
                this.Q0 = null;
                return true;
            }
        }
        return this.Q0 != null || super.onTouchEvent(motionEvent);
    }
}
