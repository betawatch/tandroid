// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ea4 extends jmc {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea4(bi9 bi9Var, Context context, int i, int i2, boolean z, vpc vpcVar, k0c k0cVar, byte b) {
        super(bi9Var, context, i, i2, z, vpcVar, k0cVar);
        this.Q = b;
    }

    @Override // jmc, ai9
    public final boolean D(cj9 cj9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(cj9Var);
        }
    }

    @Override // jmc
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == p0c.c5) {
                    return -15921907;
                }
                return p0c.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
