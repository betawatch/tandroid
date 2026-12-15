// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lu1 extends nr0 {
    public final /* synthetic */ pu1 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu1(pu1 pu1Var, Context context, int i, cyb cybVar) {
        super(i, cybVar, context);
        this.M = pu1Var;
    }

    @Override // nr0
    public final int getSideMenuWidth() {
        gw1 gw1Var = this.M.R;
        int i = gw1.Pd;
        return gw1Var.l7();
    }
}
