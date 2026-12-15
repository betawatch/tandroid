// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ms1 extends c8c {
    public final /* synthetic */ gw1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms1(gw1 gw1Var, Context context, int i, rxb rxbVar) {
        super(i, rxbVar, context);
        this.e = gw1Var;
    }

    @Override // c8c, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        gw1 gw1Var = this.e;
        aVar = ((e) gw1Var).actionBar;
        if (aVar.C() || gw1Var.Y7()) {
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
