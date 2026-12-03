// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r56 implements ng7 {
    public final /* synthetic */ nk5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public r56(LaunchActivity launchActivity, nk5 nk5Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = nk5Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // ng7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            qj.r0((e) z00.g(1, launchActivity.e0), null, of6.M0(2131748821, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // ng7
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            ue4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        bw1 bw1Var = new bw1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            bw1Var.c6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).S(bw1Var);
    }
}
