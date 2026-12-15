// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ic9 extends oo4 {
    public final /* synthetic */ nc9 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic9(nc9 nc9Var, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.V = nc9Var;
    }

    @Override // oo4
    public final int getAdditionalHeight() {
        s97 s97Var;
        nc9 nc9Var = this.V;
        if (nc9Var.I.isEmpty() || (s97Var = nc9Var.K) == null) {
            return 0;
        }
        return bm.M(8.0f) + s97Var.getMeasuredHeight();
    }
}
