// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class g35 extends v4b {
    public final /* synthetic */ wz0 A3;
    public final /* synthetic */ byte z3 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g35(s35 s35Var, Context context, int i, long j, cyb cybVar) {
        super(context, i, j, cybVar, null);
        this.A3 = s35Var;
    }

    @Override // vy0
    public final int K() {
        switch (this.z3) {
            case 1:
                return ((v4b) this.A3).K();
            default:
                return super.K();
        }
    }

    @Override // v4b, vy0, jh0
    public final m41 j() {
        switch (this.z3) {
            case 0:
                s35 s35Var = (s35) this.A3;
                return new m41(s35Var.c, s35Var.H0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g35(v4b v4bVar, Context context, int i, long j, cyb cybVar, View view) {
        super(context, i, j, cybVar, view);
        this.A3 = v4bVar;
    }
}
