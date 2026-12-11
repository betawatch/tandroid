// default package

import android.os.Bundle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rh1 extends hw1 {
    public final /* synthetic */ vy0 Zd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh1(Bundle bundle, vy0 vy0Var) {
        super(bundle);
        this.Zd = vy0Var;
    }

    @Override // hw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        vy0 vy0Var = this.Zd;
        vy0Var.U(null);
        vy0Var.show();
    }
}
