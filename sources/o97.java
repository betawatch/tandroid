// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class o97 extends md2 {
    public final /* synthetic */ wr Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o97(wr wrVar, Context context, int i, p17 p17Var, stb stbVar) {
        super(context, i, false, p17Var, stbVar);
        this.Pd = wrVar;
    }

    @Override // md2, hg0, android.view.View
    public final void invalidate() {
        super.invalidate();
        ((q97) this.Pd.d).f.invalidate();
    }

    @Override // md2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        q97 q97Var = (q97) this.Pd.d;
        int i5 = q97.e0;
        q97Var.h(this);
    }

    @Override // md2
    public final void z3(u87 u87Var, p87 p87Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(u87Var, p87Var, z, z2, z3, z4);
        q97 q97Var = (q97) this.Pd.d;
        int i = q97.e0;
        q97Var.h(this);
    }

    @Override // md2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((q97) this.Pd.d).f.invalidate();
    }
}
