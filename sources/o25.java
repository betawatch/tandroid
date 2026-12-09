// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class o25 extends h3b {
    public final /* synthetic */ byte v3 = 0;
    public final /* synthetic */ wz0 w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o25(a35 a35Var, Context context, int i, long j, iwb iwbVar) {
        super(context, i, j, iwbVar, null);
        this.w3 = a35Var;
    }

    @Override // vy0
    public final int K() {
        switch (this.v3) {
            case 1:
                return ((h3b) this.w3).K();
            default:
                return super.K();
        }
    }

    @Override // h3b, vy0, ih0
    public final m41 j() {
        switch (this.v3) {
            case 0:
                a35 a35Var = (a35) this.w3;
                return new m41(a35Var.c, a35Var.H0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o25(h3b h3bVar, Context context, int i, long j, iwb iwbVar, View view) {
        super(context, i, j, iwbVar, view);
        this.w3 = h3bVar;
    }
}
