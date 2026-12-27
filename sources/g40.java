// default package

import android.app.Activity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g40 extends oo9 {
    public boolean i3;
    public final /* synthetic */ y40 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g40(y40 y40Var, Activity activity) {
        super(activity, null);
        this.j3 = y40Var;
    }

    @Override // oo9
    public final boolean L0(float f) {
        y40 y40Var = this.j3;
        return f < y40Var.w1.getY() - ((float) y40Var.q1.getTop());
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        y40 y40Var = this.j3;
        int i5 = y40Var.k2;
        if (i5 != -1 && !y40Var.l1.r0) {
            this.i3 = true;
            y40Var.r1.g1(i5, y40Var.l2 - y40Var.q1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.i3 = false;
            y40Var.k2 = -1;
            return;
        }
        if (y40Var.j2) {
            y40Var.j2 = false;
            this.i3 = true;
            if (y40Var.I0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.i3 = false;
        }
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i3) {
            return;
        }
        super.requestLayout();
    }
}
