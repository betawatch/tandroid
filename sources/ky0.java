// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ky0 extends a {
    public final /* synthetic */ jpa H1;
    public final /* synthetic */ oy0 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky0(oy0 oy0Var, Context context, jpa jpaVar) {
        super(context, null);
        this.I1 = oy0Var;
        this.H1 = jpaVar;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        oy0 oy0Var = this.I1;
        if (oy0Var.F1 && oy0Var.G1) {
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
