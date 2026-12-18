// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ft1 extends hn1 {
    public final /* synthetic */ zw1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft1(zw1 zw1Var, f6c f6cVar, Context context) {
        super(f6cVar, context, false);
        this.B0 = zw1Var;
    }

    @Override // hn1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        zw1 zw1Var = this.B0;
        if (zw1Var.X8 == null) {
            float y = ((zw1Var.D0.getY() + zw1Var.V9) - getY()) - cm.M(4.0f);
            aVar = ((e) zw1Var).actionBar;
            if (aVar.getVisibility() == 0 || zw1Var.Ja != null) {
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
        zw1 zw1Var = this.B0;
        aVar = ((e) zw1Var).actionBar;
        if (aVar.B() || zw1Var.f8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // hn1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        zw1 zw1Var = this.B0;
        aVar = ((e) zw1Var).actionBar;
        if (aVar.B() || zw1Var.f8()) {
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
