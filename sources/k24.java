// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class k24 extends i5b {
    public final /* synthetic */ byte H3;
    public final /* synthetic */ l24 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k24(l24 l24Var, Context context, int i, kqb kqbVar, int i2) {
        super(i, kqbVar, context);
        this.I3 = l24Var;
        this.H3 = i2;
    }

    @Override // i5b
    public final boolean E1() {
        return l96.e(8200);
    }

    @Override // i5b
    public final void K1(int i) {
        k04 k04Var;
        c14 c14Var;
        super.K1(i);
        l24 l24Var = this.I3;
        x24 x24Var = l24Var.H;
        k24 k24Var = l24Var.r;
        boolean z = k24Var.getSelectedCategory() == null;
        int i2 = x24.U2;
        x24Var.L(z);
        byte b = this.H3;
        if (b == 1 && (c14Var = x24Var.J) != null) {
            c14Var.n(k24Var.getSelectedCategory() == null);
        } else if (b == 0 && (k04Var = x24Var.C0) != null) {
            k04Var.p0 = k24Var.getSelectedCategory() == null;
            k04Var.invalidate();
        }
        l24Var.g(false);
    }
}
