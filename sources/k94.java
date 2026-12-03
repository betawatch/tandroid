// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class k94 extends lfc {
    public final /* synthetic */ byte Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k94(mc9 mc9Var, Context context, int i, int i2, boolean z, jic jicVar, stb stbVar, byte b) {
        super(mc9Var, context, i, i2, z, jicVar, stbVar);
        this.Q = b;
    }

    @Override // lfc, lc9
    public final boolean D(pd9 pd9Var) {
        switch (this.Q) {
            case 0:
                return false;
            default:
                return super.D(pd9Var);
        }
    }

    @Override // lfc
    public final int I(int i) {
        switch (this.Q) {
            case 1:
                if (i == wtb.i5) {
                    return -15921907;
                }
                return wtb.v0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
