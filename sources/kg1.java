// default package

import android.os.Bundle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kg1 extends cv1 {
    public final /* synthetic */ nx0 Nd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg1(Bundle bundle, nx0 nx0Var) {
        super(bundle);
        this.Nd = nx0Var;
    }

    @Override // cv1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nx0 nx0Var = this.Nd;
        nx0Var.Y(null);
        nx0Var.show();
    }
}
