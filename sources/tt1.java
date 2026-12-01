// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class tt1 extends pq0 {
    public final /* synthetic */ xt1 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt1(xt1 xt1Var, Context context, int i, atb atbVar) {
        super(i, atbVar, context);
        this.M = xt1Var;
    }

    @Override // pq0
    public final int getSideMenuWidth() {
        ov1 ov1Var = this.M.R;
        int i = ov1.Ed;
        return ov1Var.n7();
    }
}
