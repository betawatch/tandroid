// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class k15 extends m2b {
    public final /* synthetic */ byte u3 = 1;
    public final /* synthetic */ rz0 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k15(w15 w15Var, Context context, int i, long j, nvb nvbVar) {
        super(context, i, j, nvbVar, null);
        this.v3 = w15Var;
    }

    @Override // qy0
    public final int K() {
        switch (this.u3) {
            case 1:
                return ((m2b) this.v3).K();
            default:
                return super.K();
        }
    }

    @Override // m2b, qy0, dh0
    public final h41 j() {
        switch (this.u3) {
            case 0:
                w15 w15Var = (w15) this.v3;
                return new h41(w15Var.c, w15Var.H0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k15(m2b m2bVar, Context context, int i, long j, nvb nvbVar, View view) {
        super(context, i, j, nvbVar, view);
        this.v3 = m2bVar;
    }
}
