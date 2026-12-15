// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ms1 extends n8c {
    public final /* synthetic */ gw1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms1(gw1 gw1Var, Context context, int i, cyb cybVar) {
        super(i, cybVar, context);
        this.e = gw1Var;
    }

    @Override // n8c, android.view.View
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
