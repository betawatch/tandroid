// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mu1 extends xp0 {
    public final /* synthetic */ pu1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu1(pu1 pu1Var, Context context, int i, yxb yxbVar) {
        super(i, yxbVar, context);
        this.f = pu1Var;
    }

    @Override // xp0
    public final int getSideMenuWidth() {
        gw1 gw1Var = this.f.R;
        int i = gw1.Pd;
        return gw1Var.l7();
    }
}
