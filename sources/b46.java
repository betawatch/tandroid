// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class b46 extends mz3 {
    public final /* synthetic */ o46 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b46(o46 o46Var, Context context, o36 o36Var) {
        super(o36Var, context, false, false);
        this.z1 = o46Var;
    }

    @Override // mz3
    public final boolean z0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        qd1 qd1Var = this.z1.z1;
        return qd1Var != null && qd1Var.c();
    }
}
