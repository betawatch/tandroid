// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g26 extends cz3 {
    public final /* synthetic */ s26 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g26(s26 s26Var, Context context, t16 t16Var) {
        super(t16Var, context, false, false);
        this.z1 = s26Var;
    }

    @Override // cz3
    public final boolean z0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        fd1 fd1Var = this.z1.T1;
        return fd1Var != null && fd1Var.c();
    }
}
