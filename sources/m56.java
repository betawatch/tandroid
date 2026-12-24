// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class m56 extends b04 {
    public final /* synthetic */ y56 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m56(y56 y56Var, Context context, y46 y46Var) {
        super(y46Var, context, false, false);
        this.z1 = y56Var;
    }

    @Override // b04
    public final boolean A0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        qd1 qd1Var = this.z1.B1;
        return qd1Var != null && qd1Var.c();
    }
}
