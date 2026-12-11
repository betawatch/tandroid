// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q94 extends rhc {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q94(ye9 ye9Var, Context context, int i, int i2, boolean z, qkc qkcVar, ewb ewbVar, byte b) {
        super(ye9Var, context, i, i2, z, qkcVar, ewbVar);
        this.Q = b;
    }

    @Override // rhc, xe9
    public final boolean D(zf9 zf9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(zf9Var);
        }
    }

    @Override // rhc
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == jwb.i5) {
                    return -15921907;
                }
                return jwb.w0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
