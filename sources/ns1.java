// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ns1 extends lm1 {
    public final /* synthetic */ gw1 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns1(gw1 gw1Var, cyb cybVar, Context context) {
        super(cybVar, context, false);
        this.y0 = gw1Var;
    }

    @Override // lm1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        gw1 gw1Var = this.y0;
        if (gw1Var.T8 == null) {
            float y = ((gw1Var.A0.getY() + gw1Var.R9) - getY()) - bm.M(4.0f);
            aVar = ((e) gw1Var).actionBar;
            if (aVar.getVisibility() == 0 || gw1Var.Fa != null) {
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
        gw1 gw1Var = this.y0;
        aVar = ((e) gw1Var).actionBar;
        if (aVar.C() || gw1Var.Y7()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // lm1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        gw1 gw1Var = this.y0;
        aVar = ((e) gw1Var).actionBar;
        if (aVar.C() || gw1Var.Y7()) {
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
