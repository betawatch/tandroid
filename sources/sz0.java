// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sz0 extends a {
    public final /* synthetic */ pwa I1;
    public final /* synthetic */ wz0 J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz0(wz0 wz0Var, Context context, pwa pwaVar) {
        super(context, null);
        this.J1 = wz0Var;
        this.I1 = pwaVar;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wz0 wz0Var = this.J1;
        if (wz0Var.B1 && wz0Var.C1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.I1.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTag(Object obj) {
        super.setTag(obj);
        this.J1.Q0();
    }
}
