// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mz5 extends ix3 {
    public final /* synthetic */ yz5 D1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz5(yz5 yz5Var, Context context, zy5 zy5Var) {
        super(zy5Var, context, false, false);
        this.D1 = yz5Var;
    }

    @Override // ix3
    public final boolean F0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        ic1 ic1Var = this.D1.J1;
        return ic1Var != null && ic1Var.c();
    }
}
