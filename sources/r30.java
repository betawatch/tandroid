// default package

import android.app.Activity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r30 extends kf9 {
    public boolean i3;
    public final /* synthetic */ j40 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r30(j40 j40Var, Activity activity) {
        super(activity, null);
        this.j3 = j40Var;
    }

    @Override // kf9
    public final boolean L0(float f) {
        j40 j40Var = this.j3;
        return f < j40Var.w1.getY() - ((float) j40Var.q1.getTop());
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j40 j40Var = this.j3;
        int i5 = j40Var.k2;
        if (i5 != -1 && !j40Var.l1.r0) {
            this.i3 = true;
            j40Var.r1.g1(i5, j40Var.l2 - j40Var.q1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.i3 = false;
            j40Var.k2 = -1;
            return;
        }
        if (j40Var.j2) {
            j40Var.j2 = false;
            this.i3 = true;
            if (j40Var.I0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.i3 = false;
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i3) {
            return;
        }
        super.requestLayout();
    }
}
