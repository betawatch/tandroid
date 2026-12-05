// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r26 extends ez3 {
    public final /* synthetic */ d36 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r26(d36 d36Var, Context context, e26 e26Var) {
        super(e26Var, context, false, false);
        this.z1 = d36Var;
    }

    @Override // ez3
    public final boolean z0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        gd1 gd1Var = this.z1.T1;
        return gd1Var != null && gd1Var.c();
    }
}
