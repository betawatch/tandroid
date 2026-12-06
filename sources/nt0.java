// default package

import android.os.Bundle;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nt0 extends xl3 {
    public final /* synthetic */ p J4;
    public final /* synthetic */ pt0 K4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt0(pt0 pt0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.K4 = pt0Var;
        this.J4 = pVar;
    }

    @Override // xl3
    public final boolean d3() {
        return true;
    }

    @Override // xl3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        pt0 pt0Var = this.K4;
        if (pt0Var.T1) {
            return;
        }
        pt0Var.T1 = true;
        this.J4.a("USER_DECLINED", null);
    }
}
