// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f44 extends aab {
    public final /* synthetic */ byte H3;
    public final /* synthetic */ g44 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f44(g44 g44Var, Context context, int i, hvb hvbVar, int i2) {
        super(i, hvbVar, context);
        this.I3 = g44Var;
        this.H3 = i2;
    }

    @Override // aab
    public final boolean H1() {
        return rc6.e(8200);
    }

    @Override // aab
    public final void N1(int i) {
        f24 f24Var;
        x24 x24Var;
        super.N1(i);
        g44 g44Var = this.I3;
        s44 s44Var = g44Var.H;
        f44 f44Var = g44Var.r;
        boolean z = f44Var.getSelectedCategory() == null;
        int i2 = s44.U2;
        s44Var.M(z);
        byte b = this.H3;
        if (b == 1 && (x24Var = s44Var.J) != null) {
            x24Var.n(f44Var.getSelectedCategory() == null);
        } else if (b == 0 && (f24Var = s44Var.C0) != null) {
            f24Var.p0 = f44Var.getSelectedCategory() == null;
            f24Var.invalidate();
        }
        g44Var.g(false);
    }
}
