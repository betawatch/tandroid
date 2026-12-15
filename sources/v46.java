// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class v46 extends yz3 {
    public final /* synthetic */ h56 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v46(h56 h56Var, Context context, i46 i46Var) {
        super(i46Var, context, false, false);
        this.z1 = h56Var;
    }

    @Override // yz3
    public final boolean z0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        td1 td1Var = this.z1.A1;
        return td1Var != null && td1Var.c();
    }
}
