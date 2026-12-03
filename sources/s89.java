// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s89 extends kn4 {
    public final /* synthetic */ x89 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s89(x89 x89Var, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.V = x89Var;
    }

    @Override // kn4
    public final int getAdditionalHeight() {
        n77 n77Var;
        x89 x89Var = this.V;
        if (x89Var.I.isEmpty() || (n77Var = x89Var.K) == null) {
            return 0;
        }
        return ol.M(8.0f) + n77Var.getMeasuredHeight();
    }
}
