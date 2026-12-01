// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class n16 extends jy3 {
    public final /* synthetic */ z16 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n16(z16 z16Var, Context context, a16 a16Var) {
        super(a16Var, context, false, false);
        this.z1 = z16Var;
    }

    @Override // jy3
    public final boolean z0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        tc1 tc1Var = this.z1.P1;
        return tc1Var != null && tc1Var.c();
    }
}
