// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ut1 extends yn1 {
    public final /* synthetic */ qx1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut1(qx1 qx1Var, bqd bqdVar, Context context) {
        super(bqdVar, context, false);
        this.B0 = qx1Var;
    }

    @Override // yn1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        qx1 qx1Var = this.B0;
        if (qx1Var.a9 == null) {
            float y = ((qx1Var.E0.getY() + qx1Var.Y9) - getY()) - an.M(4.0f);
            aVar = ((e) qx1Var).actionBar;
            if (aVar.getVisibility() == 0 || qx1Var.Ma != null) {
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
        qx1 qx1Var = this.B0;
        aVar = ((e) qx1Var).actionBar;
        if (aVar.D() || qx1Var.m8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // yn1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        qx1 qx1Var = this.B0;
        aVar = ((e) qx1Var).actionBar;
        if (aVar.D() || qx1Var.m8()) {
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
