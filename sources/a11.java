// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a11 extends a {
    public final /* synthetic */ c5b L1;
    public final /* synthetic */ e11 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a11(e11 e11Var, Context context, c5b c5bVar) {
        super(context, null);
        this.M1 = e11Var;
        this.L1 = c5bVar;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e11 e11Var = this.M1;
        if (e11Var.E1 && e11Var.F1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.L1.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTag(Object obj) {
        super.setTag(obj);
        this.M1.R0();
    }
}
