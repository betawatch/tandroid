// default package

import android.os.Bundle;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qt0 extends jl3 {
    public final /* synthetic */ p M4;
    public final /* synthetic */ st0 N4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt0(st0 st0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.N4 = st0Var;
        this.M4 = pVar;
    }

    @Override // jl3
    public final boolean l3() {
        return true;
    }

    @Override // jl3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        st0 st0Var = this.N4;
        if (st0Var.W1) {
            return;
        }
        st0Var.W1 = true;
        this.M4.a("USER_DECLINED", null);
    }
}
