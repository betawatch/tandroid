// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class oz0 extends a {
    public final /* synthetic */ oya I1;
    public final /* synthetic */ sz0 J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz0(sz0 sz0Var, Context context, oya oyaVar) {
        super(context, null);
        this.J1 = sz0Var;
        this.I1 = oyaVar;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sz0 sz0Var = this.J1;
        if (sz0Var.B1 && sz0Var.C1) {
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
        this.J1.R0();
    }
}
