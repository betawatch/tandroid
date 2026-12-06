// default package

import android.app.Activity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class t20 extends ce9 {
    public boolean g3;
    public final /* synthetic */ l30 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t20(l30 l30Var, Activity activity) {
        super(activity, null);
        this.h3 = l30Var;
    }

    @Override // ce9
    public final boolean J0(float f) {
        l30 l30Var = this.h3;
        return f < l30Var.t1.getY() - ((float) l30Var.n1.getTop());
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        l30 l30Var = this.h3;
        int i5 = l30Var.h2;
        if (i5 != -1 && !l30Var.i1.o0) {
            this.g3 = true;
            l30Var.o1.g1(i5, l30Var.i2 - l30Var.n1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.g3 = false;
            l30Var.h2 = -1;
            return;
        }
        if (l30Var.g2) {
            l30Var.g2 = false;
            this.g3 = true;
            if (l30Var.H0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.g3 = false;
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
