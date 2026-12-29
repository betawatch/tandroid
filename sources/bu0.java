// default package

import android.os.Bundle;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bu0 extends an3 {
    public final /* synthetic */ p M4;
    public final /* synthetic */ du0 N4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu0(du0 du0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.N4 = du0Var;
        this.M4 = pVar;
    }

    @Override // an3
    public final boolean l3() {
        return true;
    }

    @Override // an3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        du0 du0Var = this.N4;
        if (du0Var.W1) {
            return;
        }
        du0Var.W1 = true;
        this.M4.a("USER_DECLINED", null);
    }
}
