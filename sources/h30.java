// default package

import android.app.Activity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h30 extends bn9 {
    public boolean j3;
    public final /* synthetic */ z30 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h30(z30 z30Var, Activity activity) {
        super(activity, null);
        this.k3 = z30Var;
    }

    @Override // bn9
    public final boolean K0(float f) {
        z30 z30Var = this.k3;
        return f < z30Var.w1.getY() - ((float) z30Var.q1.getTop());
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        z30 z30Var = this.k3;
        int i5 = z30Var.k2;
        if (i5 != -1 && !z30Var.l1.r0) {
            this.j3 = true;
            z30Var.r1.g1(i5, z30Var.l2 - z30Var.q1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.j3 = false;
            z30Var.k2 = -1;
            return;
        }
        if (z30Var.j2) {
            z30Var.j2 = false;
            this.j3 = true;
            if (z30Var.H0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.j3 = false;
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3) {
            return;
        }
        super.requestLayout();
    }
}
