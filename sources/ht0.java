// default package

import android.os.Bundle;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ht0 extends rl3 {
    public final /* synthetic */ p I4;
    public final /* synthetic */ jt0 J4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht0(jt0 jt0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.J4 = jt0Var;
        this.I4 = pVar;
    }

    @Override // rl3
    public final boolean e3() {
        return true;
    }

    @Override // rl3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jt0 jt0Var = this.J4;
        if (jt0Var.T1) {
            return;
        }
        jt0Var.T1 = true;
        this.I4.a("USER_DECLINED", null);
    }
}
