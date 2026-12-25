// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ek9 extends nt4 {
    public final /* synthetic */ jk9 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek9(jk9 jk9Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.b0 = jk9Var;
    }

    @Override // nt4
    public final int getAdditionalHeight() {
        mg7 mg7Var;
        jk9 jk9Var = this.b0;
        if (jk9Var.L.isEmpty() || (mg7Var = jk9Var.N) == null) {
            return 0;
        }
        return cn.M(8.0f) + mg7Var.getMeasuredHeight();
    }
}
