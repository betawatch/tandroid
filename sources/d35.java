// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d35 extends s4b {
    public final /* synthetic */ wz0 A3;
    public final /* synthetic */ byte z3 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d35(p35 p35Var, Context context, int i, long j, yxb yxbVar) {
        super(context, i, j, yxbVar, null);
        this.A3 = p35Var;
    }

    @Override // vy0
    public final int K() {
        switch (this.z3) {
            case 1:
                return ((s4b) this.A3).K();
            default:
                return super.K();
        }
    }

    @Override // s4b, vy0, jh0
    public final m41 j() {
        switch (this.z3) {
            case 0:
                p35 p35Var = (p35) this.A3;
                return new m41(p35Var.c, p35Var.H0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d35(s4b s4bVar, Context context, int i, long j, yxb yxbVar, View view) {
        super(context, i, j, yxbVar, view);
        this.A3 = s4bVar;
    }
}
