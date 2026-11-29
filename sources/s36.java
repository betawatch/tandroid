// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s36 implements ne7 {
    public final /* synthetic */ hi5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public s36(LaunchActivity launchActivity, hi5 hi5Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = hi5Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // ne7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            jk.r0((e) b10.g(1, launchActivity.e0), null, nd6.M0(2131748797, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // ne7
    public final void l(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        zv1 zv1Var = new zv1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            zv1Var.c6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).S(zv1Var);
    }
}
