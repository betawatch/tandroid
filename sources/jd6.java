// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class jd6 extends bwa {
    public final ld6 R0;
    public final Paint S0;
    public pd6 T0;

    public jd6(Context context) {
        super(context);
        this.R0 = new ld6(this);
        this.S0 = new Paint(1);
    }

    private int getLinkColor() {
        return so2.p(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
    }

    @Override // bwa, android.view.View
    public void onDraw(Canvas canvas) {
        if (isClickable()) {
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight());
            int linkColor = getLinkColor();
            Paint paint = this.S0;
            paint.setColor(linkColor);
            canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
        }
        super.onDraw(canvas);
        if (isClickable() && this.R0.g(canvas)) {
            invalidate();
        }
    }

    @Override // bwa, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        ld6 ld6Var = this.R0;
        if (ld6Var != null) {
            if (motionEvent.getAction() == 0) {
                pd6 pd6Var = new pd6(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                pd6Var.d(getLinkColor());
                this.T0 = pd6Var;
                ld6Var.a(pd6Var, null);
                ed6 b = this.T0.b();
                b.e(null, 0, 0.0f, 0.0f);
                b.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                nm.i3(new m66(this, pd6Var, (byte) 16), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                ld6Var.e(true);
                if (this.T0 != null) {
                    performClick();
                }
                this.T0 = null;
                return true;
            }
            if (motionEvent.getAction() == 3) {
                ld6Var.e(true);
                this.T0 = null;
                return true;
            }
        }
        return this.T0 != null || super.onTouchEvent(motionEvent);
    }
}
