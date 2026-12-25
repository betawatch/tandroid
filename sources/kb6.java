// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kb6 extends b44 {
    public final /* synthetic */ wb6 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb6(wb6 wb6Var, Context context, wa6 wa6Var) {
        super(wa6Var, context, false, false);
        this.C1 = wb6Var;
    }

    @Override // b44
    public final boolean A0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        if1 if1Var = this.C1.E1;
        return if1Var != null && if1Var.c();
    }
}
