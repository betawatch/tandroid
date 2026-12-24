// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cu1 extends fo1 {
    public final /* synthetic */ yx1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu1(yx1 yx1Var, h8c h8cVar, Context context) {
        super(h8cVar, context, false);
        this.B0 = yx1Var;
    }

    @Override // fo1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        yx1 yx1Var = this.B0;
        if (yx1Var.Z8 == null) {
            float y = ((yx1Var.E0.getY() + yx1Var.X9) - getY()) - cn.M(4.0f);
            aVar = ((e) yx1Var).actionBar;
            if (aVar.getVisibility() == 0 || yx1Var.La != null) {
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
        yx1 yx1Var = this.B0;
        aVar = ((e) yx1Var).actionBar;
        if (aVar.D() || yx1Var.i8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // fo1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        yx1 yx1Var = this.B0;
        aVar = ((e) yx1Var).actionBar;
        if (aVar.D() || yx1Var.i8()) {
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
