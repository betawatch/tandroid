// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class au1 extends do1 {
    public final /* synthetic */ wx1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au1(wx1 wx1Var, z6c z6cVar, Context context) {
        super(z6cVar, context, false);
        this.B0 = wx1Var;
    }

    @Override // do1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        wx1 wx1Var = this.B0;
        if (wx1Var.Z8 == null) {
            float y = ((wx1Var.E0.getY() + wx1Var.X9) - getY()) - cn.M(4.0f);
            aVar = ((e) wx1Var).actionBar;
            if (aVar.getVisibility() == 0 || wx1Var.La != null) {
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
        wx1 wx1Var = this.B0;
        aVar = ((e) wx1Var).actionBar;
        if (aVar.E() || wx1Var.j8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // do1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        wx1 wx1Var = this.B0;
        aVar = ((e) wx1Var).actionBar;
        if (aVar.E() || wx1Var.j8()) {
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
