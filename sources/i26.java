// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class i26 extends dz3 {
    public final /* synthetic */ u26 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i26(u26 u26Var, Context context, v16 v16Var) {
        super(v16Var, context, false, false);
        this.z1 = u26Var;
    }

    @Override // dz3
    public final boolean z0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        gd1 gd1Var = this.z1.T1;
        return gd1Var != null && gd1Var.c();
    }
}
