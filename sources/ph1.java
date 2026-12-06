// default package

import android.os.Bundle;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ph1 extends gw1 {
    public final /* synthetic */ qy0 Vd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph1(Bundle bundle, qy0 qy0Var) {
        super(bundle);
        this.Vd = qy0Var;
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        qy0 qy0Var = this.Vd;
        qy0Var.U(null);
        qy0Var.show();
    }
}
