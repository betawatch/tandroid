// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pr1 extends wl1 {
    public final /* synthetic */ wu1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr1(wu1 wu1Var, wue wueVar, Context context) {
        super(wueVar, context, false);
        this.B0 = wu1Var;
    }

    @Override // wl1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        wu1 wu1Var = this.B0;
        if (wu1Var.a9 == null) {
            float y = ((wu1Var.E0.getY() + wu1Var.Y9) - getY()) - pm.M(4.0f);
            aVar = ((e) wu1Var).actionBar;
            if (aVar.getVisibility() == 0 || wu1Var.Ma != null) {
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
        wu1 wu1Var = this.B0;
        aVar = ((e) wu1Var).actionBar;
        if (aVar.D() || wu1Var.m8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // wl1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        wu1 wu1Var = this.B0;
        aVar = ((e) wu1Var).actionBar;
        if (aVar.D() || wu1Var.m8()) {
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
