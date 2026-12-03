// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fs1 extends fm1 {
    public final /* synthetic */ cw1 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs1(cw1 cw1Var, stb stbVar, Context context) {
        super(stbVar, context, false);
        this.z2 = cw1Var;
    }

    @Override // fm1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        cw1 cw1Var = this.z2;
        if (cw1Var.T8 == null) {
            float y = ((cw1Var.A0.getY() + cw1Var.R9) - getY()) - pl.M(4.0f);
            aVar = ((e) cw1Var).actionBar;
            if (aVar.getVisibility() == 0 || cw1Var.Ca != null) {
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
        cw1 cw1Var = this.z2;
        aVar = ((e) cw1Var).actionBar;
        if (aVar.B() || cw1Var.b8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // fm1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        cw1 cw1Var = this.z2;
        aVar = ((e) cw1Var).actionBar;
        if (aVar.B() || cw1Var.b8()) {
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
