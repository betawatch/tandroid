// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class j34 extends u7b {
    public final /* synthetic */ byte H3;
    public final /* synthetic */ k34 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j34(k34 k34Var, Context context, int i, atb atbVar, int i2) {
        super(i, atbVar, context);
        this.I3 = k34Var;
        this.H3 = i2;
    }

    @Override // u7b
    public final boolean H1() {
        return mb6.e(8200);
    }

    @Override // u7b
    public final void N1(int i) {
        j14 j14Var;
        b24 b24Var;
        super.N1(i);
        k34 k34Var = this.I3;
        w34 w34Var = k34Var.H;
        j34 j34Var = k34Var.r;
        boolean z = j34Var.getSelectedCategory() == null;
        int i2 = w34.U2;
        w34Var.M(z);
        byte b = this.H3;
        if (b == 1 && (b24Var = w34Var.J) != null) {
            b24Var.n(j34Var.getSelectedCategory() == null);
        } else if (b == 0 && (j14Var = w34Var.C0) != null) {
            j14Var.p0 = j34Var.getSelectedCategory() == null;
            j14Var.invalidate();
        }
        k34Var.g(false);
    }
}
