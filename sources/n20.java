// default package

import android.app.Activity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class n20 extends lc9 {
    public boolean f3;
    public final /* synthetic */ f30 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n20(f30 f30Var, Activity activity) {
        super(activity, null);
        this.g3 = f30Var;
    }

    @Override // lc9
    public final boolean I0(float f) {
        f30 f30Var = this.g3;
        return f < f30Var.t1.getY() - ((float) f30Var.n1.getTop());
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        f30 f30Var = this.g3;
        int i5 = f30Var.h2;
        if (i5 != -1 && !f30Var.i1.o0) {
            this.f3 = true;
            f30Var.o1.g1(i5, f30Var.i2 - f30Var.n1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.f3 = false;
            f30Var.h2 = -1;
            return;
        }
        if (f30Var.g2) {
            f30Var.g2 = false;
            this.f3 = true;
            if (f30Var.H0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.f3 = false;
        }
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
