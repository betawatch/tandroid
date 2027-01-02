// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ir1 extends pl1 {
    public final /* synthetic */ ku1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir1(ku1 ku1Var, ave aveVar, Context context) {
        super(aveVar, context, false);
        this.B0 = ku1Var;
    }

    @Override // pl1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        ku1 ku1Var = this.B0;
        if (ku1Var.a9 == null) {
            float y = ((ku1Var.E0.getY() + ku1Var.Y9) - getY()) - pm.M(4.0f);
            aVar = ((e) ku1Var).actionBar;
            if (aVar.getVisibility() == 0 || ku1Var.Ma != null) {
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
        ku1 ku1Var = this.B0;
        aVar = ((e) ku1Var).actionBar;
        if (aVar.D() || ku1Var.m8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // pl1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        ku1 ku1Var = this.B0;
        aVar = ((e) ku1Var).actionBar;
        if (aVar.D() || ku1Var.m8()) {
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
