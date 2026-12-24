// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gs1 extends im1 {
    public final /* synthetic */ zv1 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs1(zv1 zv1Var, k0c k0cVar, Context context) {
        super(k0cVar, context, false);
        this.y0 = zv1Var;
    }

    @Override // im1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        zv1 zv1Var = this.y0;
        if (zv1Var.V8 == null) {
            float y = ((zv1Var.B0.getY() + zv1Var.T9) - getY()) - bm.M(4.0f);
            aVar = ((e) zv1Var).actionBar;
            if (aVar.getVisibility() == 0 || zv1Var.Ha != null) {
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
        zv1 zv1Var = this.y0;
        aVar = ((e) zv1Var).actionBar;
        if (aVar.C() || zv1Var.a8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // im1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        zv1 zv1Var = this.y0;
        aVar = ((e) zv1Var).actionBar;
        if (aVar.C() || zv1Var.a8()) {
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
