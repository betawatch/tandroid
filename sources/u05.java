// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u05 extends p0b {
    public final /* synthetic */ byte u3 = 0;
    public final /* synthetic */ lz0 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u05(g15 g15Var, Context context, int i, long j, rtb rtbVar) {
        super(context, i, j, rtbVar, null);
        this.v3 = g15Var;
    }

    @Override // ky0
    public final int K() {
        switch (this.u3) {
            case 1:
                return ((p0b) this.v3).K();
            default:
                return super.K();
        }
    }

    @Override // p0b, ky0, xg0
    public final b41 j() {
        switch (this.u3) {
            case 0:
                g15 g15Var = (g15) this.v3;
                return new b41(g15Var.c, g15Var.H0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u05(p0b p0bVar, Context context, int i, long j, rtb rtbVar, View view) {
        super(context, i, j, rtbVar, view);
        this.v3 = p0bVar;
    }
}
