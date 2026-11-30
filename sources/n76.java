// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class n76 extends qoa {
    public final p76 N0;
    public final Paint O0;
    public t76 P0;

    public n76(Context context) {
        super(context);
        this.N0 = new p76(this);
        this.O0 = new Paint(1);
    }

    private int getLinkColor() {
        return en2.o(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
    }

    @Override // qoa, android.view.View
    public void onDraw(Canvas canvas) {
        if (isClickable()) {
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight());
            int linkColor = getLinkColor();
            Paint paint = this.O0;
            paint.setColor(linkColor);
            canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
        }
        super.onDraw(canvas);
        if (isClickable() && this.N0.g(canvas)) {
            invalidate();
        }
    }

    @Override // qoa, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        p76 p76Var = this.N0;
        if (p76Var != null) {
            if (motionEvent.getAction() == 0) {
                t76 t76Var = new t76(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                t76Var.d(getLinkColor());
                this.P0 = t76Var;
                p76Var.a(t76Var, null);
                i76 b = this.P0.b();
                b.e(null, 0, 0.0f, 0.0f);
                b.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                gl.e3(new c76(this, t76Var, (byte) 2), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                p76Var.e(true);
                if (this.P0 != null) {
                    performClick();
                }
                this.P0 = null;
                return true;
            }
            if (motionEvent.getAction() == 3) {
                p76Var.e(true);
                this.P0 = null;
                return true;
            }
        }
        return this.P0 != null || super.onTouchEvent(motionEvent);
    }
}
