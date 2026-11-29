// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class es1 extends dm1 {
    public final /* synthetic */ zv1 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es1(zv1 zv1Var, wqb wqbVar, Context context) {
        super(wqbVar, context, false);
        this.z2 = zv1Var;
    }

    @Override // dm1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        zv1 zv1Var = this.z2;
        if (zv1Var.S8 == null) {
            float y = ((zv1Var.A0.getY() + zv1Var.Q9) - getY()) - hm.L(4.0f);
            aVar = ((e) zv1Var).actionBar;
            if (aVar.getVisibility() == 0 || zv1Var.Ba != null) {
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
        zv1 zv1Var = this.z2;
        aVar = ((e) zv1Var).actionBar;
        if (aVar.z() || zv1Var.c8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // dm1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        zv1 zv1Var = this.z2;
        aVar = ((e) zv1Var).actionBar;
        if (aVar.z() || zv1Var.c8()) {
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
