// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class is1 extends om1 {
    public final /* synthetic */ yv1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is1(yv1 yv1Var, wie wieVar, Context context) {
        super(wieVar, context, false);
        this.B0 = yv1Var;
    }

    @Override // om1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        yv1 yv1Var = this.B0;
        if (yv1Var.a9 == null) {
            float y = ((yv1Var.E0.getY() + yv1Var.Y9) - getY()) - nm.M(4.0f);
            aVar = ((e) yv1Var).actionBar;
            if (aVar.getVisibility() == 0 || yv1Var.Ma != null) {
                y -= a.getCurrentActionBarHeight() / 2.0f;
            }
            if (y <= 0.0f) {
                super.onDraw(canvas);
            } else if (y < getMeasuredHeight()) {
                canvas.save();
                canvas.clipRect(0.0f, y, getMeasuredWidth(), getMeasuredHeight());
                super.onDraw(canvas);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        yv1 yv1Var = this.B0;
        aVar = ((e) yv1Var).actionBar;
        if (aVar.D() || yv1Var.m8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // om1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        yv1 yv1Var = this.B0;
        aVar = ((e) yv1Var).actionBar;
        if (aVar.D() || yv1Var.m8()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
