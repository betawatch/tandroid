// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h06 extends fy3 {
    public final /* synthetic */ t06 D1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h06(t06 t06Var, Context context, uz5 uz5Var) {
        super(uz5Var, context, false, false);
        this.D1 = t06Var;
    }

    @Override // fy3
    public final boolean F0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        id1 id1Var = this.D1.P1;
        return id1Var != null && id1Var.c();
    }
}
