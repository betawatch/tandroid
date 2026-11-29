// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class i86 extends yoa {
    public final k86 N0;
    public final Paint O0;
    public o86 P0;

    public i86(Context context) {
        super(context);
        this.N0 = new k86(this);
        this.O0 = new Paint(1);
    }

    private int getLinkColor() {
        return co2.p(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
    }

    @Override // yoa, android.view.View
    public void onDraw(Canvas canvas) {
        if (isClickable()) {
            RectF rectF = hm.P;
            rectF.set(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight());
            int linkColor = getLinkColor();
            Paint paint = this.O0;
            paint.setColor(linkColor);
            canvas.drawRoundRect(rectF, hm.L(4.0f), hm.L(4.0f), paint);
        }
        super.onDraw(canvas);
        if (isClickable() && this.N0.g(canvas)) {
            invalidate();
        }
    }

    @Override // yoa, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        k86 k86Var = this.N0;
        if (k86Var != null) {
            byte b = 3;
            if (motionEvent.getAction() == 0) {
                o86 o86Var = new o86(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                o86Var.d(getLinkColor());
                this.P0 = o86Var;
                k86Var.a(o86Var, null);
                d86 b2 = this.P0.b();
                b2.e(null, 0, 0.0f, 0.0f);
                b2.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                hm.d3(new x56(this, o86Var, b), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                k86Var.e(true);
                if (this.P0 != null) {
                    performClick();
                }
                this.P0 = null;
                return true;
            }
            if (motionEvent.getAction() == 3) {
                k86Var.e(true);
                this.P0 = null;
                return true;
            }
        }
        return this.P0 != null || super.onTouchEvent(motionEvent);
    }
}
