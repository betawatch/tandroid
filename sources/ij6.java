// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ij6 extends j4b {
    public final kj6 R0;
    public final Paint S0;
    public oj6 T0;

    public ij6(Context context) {
        super(context);
        this.R0 = new kj6(this);
        this.S0 = new Paint(1);
    }

    private int getLinkColor() {
        return fr2.p(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
    }

    @Override // j4b, android.view.View
    public void onDraw(Canvas canvas) {
        if (isClickable()) {
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight());
            int linkColor = getLinkColor();
            Paint paint = this.S0;
            paint.setColor(linkColor);
            canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
        }
        super.onDraw(canvas);
        if (isClickable() && this.R0.g(canvas)) {
            invalidate();
        }
    }

    @Override // j4b, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        kj6 kj6Var = this.R0;
        if (kj6Var != null) {
            if (motionEvent.getAction() == 0) {
                oj6 oj6Var = new oj6(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                oj6Var.d(getLinkColor());
                this.T0 = oj6Var;
                kj6Var.a(oj6Var, null);
                dj6 b = this.T0.b();
                b.e(null, 0, 0.0f, 0.0f);
                b.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                an.i3(new fc6(this, oj6Var, (byte) 16), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                kj6Var.e(true);
                if (this.T0 != null) {
                    performClick();
                }
                this.T0 = null;
                return true;
            }
            if (motionEvent.getAction() == 3) {
                kj6Var.e(true);
                this.T0 = null;
                return true;
            }
        }
        return this.T0 != null || super.onTouchEvent(motionEvent);
    }
}
