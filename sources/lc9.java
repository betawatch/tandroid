// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lc9 extends qo4 {
    public final /* synthetic */ qc9 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc9(qc9 qc9Var, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.V = qc9Var;
    }

    @Override // qo4
    public final int getAdditionalHeight() {
        v97 v97Var;
        qc9 qc9Var = this.V;
        if (qc9Var.I.isEmpty() || (v97Var = qc9Var.K) == null) {
            return 0;
        }
        return bm.M(8.0f) + v97Var.getMeasuredHeight();
    }
}
