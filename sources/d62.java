// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class d62 extends mb6 {
    public final /* synthetic */ d42 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d62(d42 d42Var, Context context) {
        super(context);
        this.r = d42Var;
    }

    @Override // mb6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        i62 i62Var = (i62) this.r.V;
        return k - (i62Var.g0.getPaddingTop() - (i62Var.I0 - i62Var.H0));
    }

    @Override // mb6
    public final int m(int i) {
        return super.m(i) << 2;
    }
}
