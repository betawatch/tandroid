// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class bd6 extends wva {
    public final dd6 O0;
    public final Paint P0;
    public hd6 Q0;

    public bd6(Context context) {
        super(context);
        this.O0 = new dd6(this);
        this.P0 = new Paint(1);
    }

    private int getLinkColor() {
        return hp2.o(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
    }

    @Override // wva, android.view.View
    public void onDraw(Canvas canvas) {
        if (isClickable()) {
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight());
            int linkColor = getLinkColor();
            Paint paint = this.P0;
            paint.setColor(linkColor);
            canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        }
        super.onDraw(canvas);
        if (isClickable() && this.O0.g(canvas)) {
            invalidate();
        }
    }

    @Override // wva, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        dd6 dd6Var = this.O0;
        if (dd6Var != null) {
            if (motionEvent.getAction() == 0) {
                hd6 hd6Var = new hd6(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                hd6Var.d(getLinkColor());
                this.Q0 = hd6Var;
                dd6Var.a(hd6Var, null);
                wc6 b = this.Q0.b();
                b.e(null, 0, 0.0f, 0.0f);
                b.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                bm.g3(new a86(this, hd6Var, (byte) 7), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                dd6Var.e(true);
                if (this.Q0 != null) {
                    performClick();
                }
                this.Q0 = null;
                return true;
            }
            if (motionEvent.getAction() == 3) {
                dd6Var.e(true);
                this.Q0 = null;
                return true;
            }
        }
        return this.Q0 != null || super.onTouchEvent(motionEvent);
    }
}
