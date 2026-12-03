// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hz0 extends a {
    public final /* synthetic */ osa I1;
    public final /* synthetic */ lz0 J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz0(lz0 lz0Var, Context context, osa osaVar) {
        super(context, null);
        this.J1 = lz0Var;
        this.I1 = osaVar;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        lz0 lz0Var = this.J1;
        if (lz0Var.B1 && lz0Var.C1) {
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
