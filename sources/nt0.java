// default package

import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nt0 extends dk3 {
    public final /* synthetic */ p M4;
    public final /* synthetic */ pt0 N4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt0(pt0 pt0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.N4 = pt0Var;
        this.M4 = pVar;
    }

    @Override // dk3
    public final boolean l3() {
        return true;
    }

    @Override // dk3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        pt0 pt0Var = this.N4;
        if (pt0Var.W1) {
            return;
        }
        pt0Var.W1 = true;
        this.M4.a("USER_DECLINED", null);
    }
}
