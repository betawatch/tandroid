// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gr1 extends fl1 {
    public final /* synthetic */ cv1 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr1(cv1 cv1Var, trb trbVar, Context context) {
        super(trbVar, context, false);
        this.z2 = cv1Var;
    }

    @Override // fl1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        cv1 cv1Var = this.z2;
        if (cv1Var.T8 == null) {
            float y = ((cv1Var.A0.getY() + cv1Var.R9) - getY()) - hl.M(4.0f);
            aVar = ((e) cv1Var).actionBar;
            if (aVar.getVisibility() == 0 || cv1Var.Ca != null) {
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
        cv1 cv1Var = this.z2;
        aVar = ((e) cv1Var).actionBar;
        if (aVar.y() || cv1Var.a8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // fl1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        cv1 cv1Var = this.z2;
        aVar = ((e) cv1Var).actionBar;
        if (aVar.y() || cv1Var.a8()) {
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
