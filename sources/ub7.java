// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ub7 extends yd2 {
    public final /* synthetic */ js je;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub7(js jsVar, Context context, int i, v37 v37Var, yxb yxbVar) {
        super(context, i, false, v37Var, yxbVar);
        this.je = jsVar;
    }

    @Override // yd2
    public final void B3(ab7 ab7Var, va7 va7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.B3(ab7Var, va7Var, z, z2, z3, z4);
        wb7 wb7Var = (wb7) this.je.d;
        int i = wb7.e0;
        wb7Var.h(this);
    }

    @Override // yd2, android.view.View, mwb
    public final void invalidate() {
        super.invalidate();
        ((wb7) this.je.d).f.invalidate();
    }

    @Override // yd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        wb7 wb7Var = (wb7) this.je.d;
        int i5 = wb7.e0;
        wb7Var.h(this);
    }

    @Override // yd2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((wb7) this.je.d).f.invalidate();
    }
}
