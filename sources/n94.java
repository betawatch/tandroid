// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n94 extends hhc {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n94(ce9 ce9Var, Context context, int i, int i2, boolean z, fkc fkcVar, nvb nvbVar, byte b) {
        super(ce9Var, context, i, i2, z, fkcVar, nvbVar);
        this.Q = b;
    }

    @Override // hhc, be9
    public final boolean D(ef9 ef9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(ef9Var);
        }
    }

    @Override // hhc
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == svb.i5) {
                    return -15921907;
                }
                return svb.w0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
