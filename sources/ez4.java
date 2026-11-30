// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ez4 extends sya {
    public final /* synthetic */ byte y3 = 0;
    public final /* synthetic */ oy0 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez4(qz4 qz4Var, Context context, int i, long j, trb trbVar) {
        super(context, i, j, trbVar, null);
        this.z3 = qz4Var;
    }

    @Override // nx0
    public final int O() {
        switch (this.y3) {
            case 1:
                return ((sya) this.z3).O();
            default:
                return super.O();
        }
    }

    @Override // sya, nx0, ag0
    public final e31 j() {
        switch (this.y3) {
            case 0:
                qz4 qz4Var = (qz4) this.z3;
                return new e31(qz4Var.c, qz4Var.J0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez4(sya syaVar, Context context, int i, long j, trb trbVar, View view) {
        super(context, i, j, trbVar, view);
        this.z3 = syaVar;
    }
}
