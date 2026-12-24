// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class qj6 extends p5b {
    public final sj6 R0;
    public final Paint S0;
    public wj6 T0;

    public qj6(Context context) {
        super(context);
        this.R0 = new sj6(this);
        this.S0 = new Paint(1);
    }

    private int getLinkColor() {
        return or2.p(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
    }

    @Override // p5b, android.view.View
    public void onDraw(Canvas canvas) {
        if (isClickable()) {
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight());
            int linkColor = getLinkColor();
            Paint paint = this.S0;
            paint.setColor(linkColor);
            canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint);
        }
        super.onDraw(canvas);
        if (isClickable() && this.R0.g(canvas)) {
            invalidate();
        }
    }

    @Override // p5b, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        sj6 sj6Var = this.R0;
        if (sj6Var != null) {
            if (motionEvent.getAction() == 0) {
                wj6 wj6Var = new wj6(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                wj6Var.d(getLinkColor());
                this.T0 = wj6Var;
                sj6Var.a(wj6Var, null);
                lj6 b = this.T0.b();
                b.e(null, 0, 0.0f, 0.0f);
                b.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                cn.h3(new pc6(this, wj6Var, (byte) 16), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                sj6Var.e(true);
                if (this.T0 != null) {
                    performClick();
                }
                this.T0 = null;
                return true;
            }
            if (motionEvent.getAction() == 3) {
                sj6Var.e(true);
                this.T0 = null;
                return true;
            }
        }
        return this.T0 != null || super.onTouchEvent(motionEvent);
    }
}
