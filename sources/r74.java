// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r74 extends ccc {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r74(l99 l99Var, Context context, int i, int i2, boolean z, zec zecVar, kqb kqbVar, byte b) {
        super(l99Var, context, i, i2, z, zecVar, kqbVar);
        this.Q = b;
    }

    @Override // ccc, k99
    public final boolean D(na9 na9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(na9Var);
        }
    }

    @Override // ccc
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == pqb.i5) {
                    return -15921907;
                }
                return pqb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
