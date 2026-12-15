// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sz0 extends a {
    public final /* synthetic */ nwa I1;
    public final /* synthetic */ wz0 J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz0(wz0 wz0Var, Context context, nwa nwaVar) {
        super(context, null);
        this.J1 = wz0Var;
        this.I1 = nwaVar;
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
