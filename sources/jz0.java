// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jz0 extends a {
    public final /* synthetic */ rpa H1;
    public final /* synthetic */ nz0 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz0(nz0 nz0Var, Context context, rpa rpaVar) {
        super(context, null);
        this.I1 = nz0Var;
        this.H1 = rpaVar;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        nz0 nz0Var = this.I1;
        if (nz0Var.F1 && nz0Var.G1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.H1.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTag(Object obj) {
        super.setTag(obj);
        this.I1.W0();
    }
}
