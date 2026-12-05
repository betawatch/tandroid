// default package

import android.app.Activity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class o20 extends td9 {
    public boolean f3;
    public final /* synthetic */ g30 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o20(g30 g30Var, Activity activity) {
        super(activity, null);
        this.g3 = g30Var;
    }

    @Override // td9
    public final boolean I0(float f) {
        g30 g30Var = this.g3;
        return f < g30Var.t1.getY() - ((float) g30Var.n1.getTop());
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g30 g30Var = this.g3;
        int i5 = g30Var.h2;
        if (i5 != -1 && !g30Var.i1.o0) {
            this.f3 = true;
            g30Var.o1.g1(i5, g30Var.i2 - g30Var.n1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.f3 = false;
            g30Var.h2 = -1;
            return;
        }
        if (g30Var.g2) {
            g30Var.g2 = false;
            this.f3 = true;
            if (g30Var.H0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.f3 = false;
        }
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
