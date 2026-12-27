// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fb6 extends y34 {
    public final /* synthetic */ rb6 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb6(rb6 rb6Var, Context context, ra6 ra6Var) {
        super(ra6Var, context, false, false);
        this.C1 = rb6Var;
    }

    @Override // y34
    public final boolean A0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        ef1 ef1Var = this.C1.E1;
        return ef1Var != null && ef1Var.c();
    }
}
