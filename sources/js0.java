// default package

import android.os.Bundle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class js0 extends gk3 {
    public final /* synthetic */ p I4;
    public final /* synthetic */ ls0 J4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js0(ls0 ls0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.J4 = ls0Var;
        this.I4 = pVar;
    }

    @Override // gk3
    public final boolean d3() {
        return true;
    }

    @Override // gk3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ls0 ls0Var = this.J4;
        if (ls0Var.X1) {
            return;
        }
        ls0Var.X1 = true;
        this.I4.a("USER_DECLINED", null);
    }
}
