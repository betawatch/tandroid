// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class m97 extends ld2 {
    public final /* synthetic */ vr Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m97(vr vrVar, Context context, int i, n17 n17Var, rtb rtbVar) {
        super(context, i, false, n17Var, rtbVar);
        this.Pd = vrVar;
    }

    @Override // ld2, gg0, android.view.View
    public final void invalidate() {
        super.invalidate();
        ((o97) this.Pd.d).f.invalidate();
    }

    @Override // ld2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        o97 o97Var = (o97) this.Pd.d;
        int i5 = o97.e0;
        o97Var.h(this);
    }

    @Override // ld2
    public final void z3(s87 s87Var, n87 n87Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(s87Var, n87Var, z, z2, z3, z4);
        o97 o97Var = (o97) this.Pd.d;
        int i = o97.e0;
        o97Var.h(this);
    }

    @Override // ld2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((o97) this.Pd.d).f.invalidate();
    }
}
