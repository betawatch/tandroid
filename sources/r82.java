// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class r82 extends dc6 {
    public final /* synthetic */ x32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r82(x32 x32Var, Context context) {
        super(context);
        this.r = x32Var;
    }

    @Override // dc6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        v82 v82Var = (v82) this.r.V;
        return nu9.f(8.0f, v82Var.L.getPaddingTop() - v82Var.d.T.c, k);
    }

    @Override // dc6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
