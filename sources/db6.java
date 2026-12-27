// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class db6 extends x34 {
    public final /* synthetic */ pb6 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db6(pb6 pb6Var, Context context, pa6 pa6Var) {
        super(pa6Var, context, false, false);
        this.C1 = pb6Var;
    }

    @Override // x34
    public final boolean A0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        df1 df1Var = this.C1.E1;
        return df1Var != null && df1Var.c();
    }
}
