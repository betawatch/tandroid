// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class oj6 extends q4b {
    public final qj6 R0;
    public final Paint S0;
    public uj6 T0;

    public oj6(Context context) {
        super(context);
        this.R0 = new qj6(this);
        this.S0 = new Paint(1);
    }

    private int getLinkColor() {
        return mr2.p(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
    }

    @Override // q4b, android.view.View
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

    @Override // q4b, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        qj6 qj6Var = this.R0;
        if (qj6Var != null) {
            if (motionEvent.getAction() == 0) {
                uj6 uj6Var = new uj6(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                uj6Var.d(getLinkColor());
                this.T0 = uj6Var;
                qj6Var.a(uj6Var, null);
                jj6 b = this.T0.b();
                b.e(null, 0, 0.0f, 0.0f);
                b.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                cn.h3(new mc6(this, uj6Var, (byte) 16), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                qj6Var.e(true);
                if (this.T0 != null) {
                    performClick();
                }
                this.T0 = null;
                return true;
            }
            if (motionEvent.getAction() == 3) {
                qj6Var.e(true);
                this.T0 = null;
                return true;
            }
        }
        return this.T0 != null || super.onTouchEvent(motionEvent);
    }
}
