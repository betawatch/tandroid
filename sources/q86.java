// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class q86 extends xpa {
    public final s86 N0;
    public final Paint O0;
    public w86 P0;

    public q86(Context context) {
        super(context);
        this.N0 = new s86(this);
        this.O0 = new Paint(1);
    }

    private int getLinkColor() {
        return fn2.o(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
    }

    @Override // xpa, android.view.View
    public void onDraw(Canvas canvas) {
        if (isClickable()) {
            RectF rectF = hl.P;
            rectF.set(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight());
            int linkColor = getLinkColor();
            Paint paint = this.O0;
            paint.setColor(linkColor);
            canvas.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint);
        }
        super.onDraw(canvas);
        if (isClickable() && this.N0.g(canvas)) {
            invalidate();
        }
    }

    @Override // xpa, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        s86 s86Var = this.N0;
        if (s86Var != null) {
            byte b = 3;
            if (motionEvent.getAction() == 0) {
                w86 w86Var = new w86(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                w86Var.d(getLinkColor());
                this.P0 = w86Var;
                s86Var.a(w86Var, null);
                l86 b2 = this.P0.b();
                b2.e(null, 0, 0.0f, 0.0f);
                b2.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                hl.e3(new f66(this, w86Var, b), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                s86Var.e(true);
                if (this.P0 != null) {
                    performClick();
                }
                this.P0 = null;
                return true;
            }
            if (motionEvent.getAction() == 3) {
                s86Var.e(true);
                this.P0 = null;
                return true;
            }
        }
        return this.P0 != null || super.onTouchEvent(motionEvent);
    }
}
