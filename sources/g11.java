// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g11 extends a {
    public final /* synthetic */ i6b L1;
    public final /* synthetic */ k11 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g11(k11 k11Var, Context context, i6b i6bVar) {
        super(context, null);
        this.M1 = k11Var;
        this.L1 = i6bVar;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k11 k11Var = this.M1;
        if (k11Var.E1 && k11Var.F1) {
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
