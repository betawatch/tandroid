// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class md4 extends ksc {
    public final /* synthetic */ byte T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ md4(bn9 bn9Var, Context context, int i, int i2, boolean z, rvc rvcVar, f6c f6cVar, byte b) {
        super(bn9Var, context, i, i2, z, rvcVar, f6cVar);
        this.T = b;
    }

    @Override // ksc, an9
    public final boolean D(co9 co9Var) {
        switch (this.T) {
            case 0:
                return false;
            default:
                return super.D(co9Var);
        }
    }

    @Override // ksc
    public final int I(int i) {
        switch (this.T) {
            case 1:
                if (i == j6c.c5) {
                    return -15921907;
                }
                return j6c.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
