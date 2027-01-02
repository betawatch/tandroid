// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class s76 extends nka {
    public final u76 R0;
    public final Paint S0;
    public y76 T0;

    public s76(Context context) {
        super(context);
        this.R0 = new u76(this);
        this.S0 = new Paint(1);
    }

    private int getLinkColor() {
        return im2.p(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
    }

    @Override // nka, android.view.View
    public void onDraw(Canvas canvas) {
        if (isClickable()) {
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight());
            int linkColor = getLinkColor();
            Paint paint = this.S0;
            paint.setColor(linkColor);
            canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint);
        }
        super.onDraw(canvas);
        if (isClickable() && this.R0.h(canvas)) {
            invalidate();
        }
    }

    @Override // nka, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        u76 u76Var = this.R0;
        if (u76Var != null) {
            if (motionEvent.getAction() == 0) {
                y76 y76Var = new y76(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                y76Var.d(getLinkColor());
                this.T0 = y76Var;
                u76Var.a(y76Var, null);
                n76 b = this.T0.b();
                b.e(null, 0, 0.0f, 0.0f);
                b.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                pm.i3(new y06(this, y76Var, (byte) 16), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                u76Var.f(true);
                if (this.T0 != null) {
                    performClick();
                }
                this.T0 = null;
                return true;
            }
            if (motionEvent.getAction() == 3) {
                u76Var.f(true);
                this.T0 = null;
                return true;
            }
        }
        return this.T0 != null || super.onTouchEvent(motionEvent);
    }
}
