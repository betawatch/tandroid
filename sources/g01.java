// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g01 extends a {
    public final /* synthetic */ l4b L1;
    public final /* synthetic */ k01 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g01(k01 k01Var, Context context, l4b l4bVar) {
        super(context, null);
        this.M1 = k01Var;
        this.L1 = l4bVar;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k01 k01Var = this.M1;
        if (k01Var.E1 && k01Var.F1) {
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
        this.M1.Q0();
    }
}
