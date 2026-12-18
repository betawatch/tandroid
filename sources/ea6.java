// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ea6 extends v24 {
    public final /* synthetic */ ra6 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea6(ra6 ra6Var, Context context, r96 r96Var) {
        super(r96Var, context, false, false);
        this.C1 = ra6Var;
    }

    @Override // v24
    public final boolean y0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        ke1 ke1Var = this.C1.D1;
        return ke1Var != null && ke1Var.c();
    }
}
