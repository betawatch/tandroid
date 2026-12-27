// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class je4 extends kce {
    public final /* synthetic */ byte T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ je4(pn9 pn9Var, Context context, int i, int i2, boolean z, xfe xfeVar, bqd bqdVar, byte b) {
        super(pn9Var, context, i, i2, z, xfeVar, bqdVar);
        this.T = b;
    }

    @Override // kce, on9
    public final boolean D(qo9 qo9Var) {
        switch (this.T) {
            case 0:
                return false;
            default:
                return super.D(qo9Var);
        }
    }

    @Override // kce
    public final int I(int i) {
        switch (this.T) {
            case 1:
                if (i == fqd.c5) {
                    return -15921907;
                }
                return fqd.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
