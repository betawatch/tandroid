// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qb7 extends yd2 {
    public final /* synthetic */ js je;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb7(js jsVar, Context context, int i, s37 s37Var, rxb rxbVar) {
        super(context, i, false, s37Var, rxbVar);
        this.je = jsVar;
    }

    @Override // yd2
    public final void A3(xa7 xa7Var, sa7 sa7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.A3(xa7Var, sa7Var, z, z2, z3, z4);
        sb7 sb7Var = (sb7) this.je.d;
        int i = sb7.e0;
        sb7Var.h(this);
    }

    @Override // yd2, android.view.View, fwb
    public final void invalidate() {
        super.invalidate();
        ((sb7) this.je.d).f.invalidate();
    }

    @Override // yd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        sb7 sb7Var = (sb7) this.je.d;
        int i5 = sb7.e0;
        sb7Var.h(this);
    }

    @Override // yd2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((sb7) this.je.d).f.invalidate();
    }
}
