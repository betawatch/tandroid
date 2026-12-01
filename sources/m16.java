// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class m16 extends iy3 {
    public final /* synthetic */ y16 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m16(y16 y16Var, Context context, z06 z06Var) {
        super(z06Var, context, false, false);
        this.z1 = y16Var;
    }

    @Override // iy3
    public final boolean z0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        tc1 tc1Var = this.z1.P1;
        return tc1Var != null && tc1Var.c();
    }
}
