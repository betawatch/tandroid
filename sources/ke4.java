// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ke4 extends wde {
    public final /* synthetic */ byte T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ke4(oo9 oo9Var, Context context, int i, int i2, boolean z, jhe jheVar, krd krdVar, byte b) {
        super(oo9Var, context, i, i2, z, jheVar, krdVar);
        this.T = b;
    }

    @Override // wde, no9
    public final boolean D(pp9 pp9Var) {
        switch (this.T) {
            case 0:
                return false;
            default:
                return super.D(pp9Var);
        }
    }

    @Override // wde
    public final int I(int i) {
        switch (this.T) {
            case 1:
                if (i == ord.c5) {
                    return -15921907;
                }
                return ord.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
