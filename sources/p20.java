// default package

import android.app.Activity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p20 extends u99 {
    public boolean f3;
    public final /* synthetic */ i30 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p20(i30 i30Var, Activity activity) {
        super(activity, null);
        this.g3 = i30Var;
    }

    @Override // u99
    public final boolean G0(float f) {
        i30 i30Var = this.g3;
        return f < i30Var.x1.getY() - ((float) i30Var.r1.getTop());
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        i30 i30Var = this.g3;
        int i5 = i30Var.l2;
        if (i5 != -1 && !i30Var.m1.o0) {
            this.f3 = true;
            i30Var.s1.g1(i5, i30Var.m2 - i30Var.r1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.f3 = false;
            i30Var.l2 = -1;
            return;
        }
        if (i30Var.k2) {
            i30Var.k2 = false;
            this.f3 = true;
            if (i30Var.N0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.f3 = false;
        }
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
