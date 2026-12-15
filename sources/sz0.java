// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sz0 extends a {
    public final /* synthetic */ mwa I1;
    public final /* synthetic */ wz0 J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz0(wz0 wz0Var, Context context, mwa mwaVar) {
        super(context, null);
        this.J1 = wz0Var;
        this.I1 = mwaVar;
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
