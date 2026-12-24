// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class re4 extends suc {
    public final /* synthetic */ byte T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ re4(uo9 uo9Var, Context context, int i, int i2, boolean z, dyc dycVar, h8c h8cVar, byte b) {
        super(uo9Var, context, i, i2, z, dycVar, h8cVar);
        this.T = b;
    }

    @Override // suc, to9
    public final boolean D(vp9 vp9Var) {
        switch (this.T) {
            case 0:
                return false;
            default:
                return super.D(vp9Var);
        }
    }

    @Override // suc
    public final int I(int i) {
        switch (this.T) {
            case 1:
                if (i == l8c.c5) {
                    return -15921907;
                }
                return l8c.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
