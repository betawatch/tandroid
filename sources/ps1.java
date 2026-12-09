// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ps1 extends pm1 {
    public final /* synthetic */ kw1 y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps1(kw1 kw1Var, iwb iwbVar, Context context) {
        super(iwbVar, context, false);
        this.y2 = kw1Var;
    }

    @Override // pm1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        kw1 kw1Var = this.y2;
        if (kw1Var.T8 == null) {
            float y = ((kw1Var.A0.getY() + kw1Var.R9) - getY()) - bm.M(4.0f);
            aVar = ((e) kw1Var).actionBar;
            if (aVar.getVisibility() == 0 || kw1Var.Ca != null) {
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
        kw1 kw1Var = this.y2;
        aVar = ((e) kw1Var).actionBar;
        if (aVar.C() || kw1Var.b8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // pm1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        kw1 kw1Var = this.y2;
        aVar = ((e) kw1Var).actionBar;
        if (aVar.C() || kw1Var.b8()) {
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
