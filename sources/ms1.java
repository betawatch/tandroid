// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ms1 extends l8c {
    public final /* synthetic */ gw1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms1(gw1 gw1Var, Context context, int i, ayb aybVar) {
        super(i, aybVar, context);
        this.e = gw1Var;
    }

    @Override // l8c, android.view.View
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
