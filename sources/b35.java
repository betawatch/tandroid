// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class b35 extends p4b {
    public final /* synthetic */ wz0 A3;
    public final /* synthetic */ byte z3 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b35(n35 n35Var, Context context, int i, long j, rxb rxbVar) {
        super(context, i, j, rxbVar, null);
        this.A3 = n35Var;
    }

    @Override // vy0
    public final int K() {
        switch (this.z3) {
            case 1:
                return ((p4b) this.A3).K();
            default:
                return super.K();
        }
    }

    @Override // p4b, vy0, jh0
    public final m41 j() {
        switch (this.z3) {
            case 0:
                n35 n35Var = (n35) this.A3;
                return new m41(n35Var.c, n35Var.H0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b35(p4b p4bVar, Context context, int i, long j, rxb rxbVar, View view) {
        super(context, i, j, rxbVar, view);
        this.A3 = p4bVar;
    }
}
