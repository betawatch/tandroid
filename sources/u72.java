// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u72 extends wh6 {
    public final /* synthetic */ u52 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u72(u52 u52Var, Context context) {
        super(context);
        this.r = u52Var;
    }

    @Override // wh6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        z72 z72Var = (z72) this.r.V;
        return k - (z72Var.j0.getPaddingTop() - (z72Var.L0 - z72Var.K0));
    }

    @Override // wh6
    public final int m(int i) {
        return super.m(i) << 2;
    }
}
