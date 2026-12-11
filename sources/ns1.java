// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ns1 extends mm1 {
    public final /* synthetic */ hw1 y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns1(hw1 hw1Var, ewb ewbVar, Context context) {
        super(ewbVar, context, false);
        this.y2 = hw1Var;
    }

    @Override // mm1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        hw1 hw1Var = this.y2;
        if (hw1Var.T8 == null) {
            float y = ((hw1Var.A0.getY() + hw1Var.R9) - getY()) - am.M(4.0f);
            aVar = ((e) hw1Var).actionBar;
            if (aVar.getVisibility() == 0 || hw1Var.Ga != null) {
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
        hw1 hw1Var = this.y2;
        aVar = ((e) hw1Var).actionBar;
        if (aVar.C() || hw1Var.c8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // mm1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        hw1 hw1Var = this.y2;
        aVar = ((e) hw1Var).actionBar;
        if (aVar.C() || hw1Var.c8()) {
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
