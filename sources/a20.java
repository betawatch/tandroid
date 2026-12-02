// default package

import android.app.Activity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class a20 extends ub9 {
    public boolean f3;
    public final /* synthetic */ s20 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a20(s20 s20Var, Activity activity) {
        super(activity, null);
        this.g3 = s20Var;
    }

    @Override // ub9
    public final boolean I0(float f) {
        s20 s20Var = this.g3;
        return f < s20Var.t1.getY() - ((float) s20Var.n1.getTop());
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        s20 s20Var = this.g3;
        int i5 = s20Var.h2;
        if (i5 != -1 && !s20Var.i1.o0) {
            this.f3 = true;
            s20Var.o1.g1(i5, s20Var.i2 - s20Var.n1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.f3 = false;
            s20Var.h2 = -1;
            return;
        }
        if (s20Var.g2) {
            s20Var.g2 = false;
            this.f3 = true;
            if (s20Var.H0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.f3 = false;
        }
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
