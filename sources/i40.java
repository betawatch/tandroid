// default package

import android.app.Activity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class i40 extends un9 {
    public boolean i3;
    public final /* synthetic */ a50 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i40(a50 a50Var, Activity activity) {
        super(activity, null);
        this.j3 = a50Var;
    }

    @Override // un9
    public final boolean L0(float f) {
        a50 a50Var = this.j3;
        return f < a50Var.w1.getY() - ((float) a50Var.q1.getTop());
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a50 a50Var = this.j3;
        int i5 = a50Var.k2;
        if (i5 != -1 && !a50Var.l1.r0) {
            this.i3 = true;
            a50Var.r1.g1(i5, a50Var.l2 - a50Var.q1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.i3 = false;
            a50Var.k2 = -1;
            return;
        }
        if (a50Var.j2) {
            a50Var.j2 = false;
            this.i3 = true;
            if (a50Var.I0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.i3 = false;
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i3) {
            return;
        }
        super.requestLayout();
    }
}
