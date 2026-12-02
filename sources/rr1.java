// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class rr1 extends rl1 {
    public final /* synthetic */ ov1 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr1(ov1 ov1Var, atb atbVar, Context context) {
        super(atbVar, context, false);
        this.z2 = ov1Var;
    }

    @Override // rl1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        ov1 ov1Var = this.z2;
        if (ov1Var.T8 == null) {
            float y = ((ov1Var.A0.getY() + ov1Var.R9) - getY()) - gl.M(4.0f);
            aVar = ((e) ov1Var).actionBar;
            if (aVar.getVisibility() == 0 || ov1Var.Ca != null) {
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
        ov1 ov1Var = this.z2;
        aVar = ((e) ov1Var).actionBar;
        if (aVar.C() || ov1Var.b8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // rl1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        ov1 ov1Var = this.z2;
        aVar = ((e) ov1Var).actionBar;
        if (aVar.C() || ov1Var.b8()) {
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
