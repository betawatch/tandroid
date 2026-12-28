// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hs1 extends dte {
    public final /* synthetic */ yv1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs1(yv1 yv1Var, Context context, int i, wie wieVar) {
        super(i, wieVar, context);
        this.e = yv1Var;
    }

    @Override // dte, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        yv1 yv1Var = this.e;
        aVar = ((e) yv1Var).actionBar;
        if (aVar.D() || yv1Var.m8()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
