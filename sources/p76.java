// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p76 implements mi7 {
    public final /* synthetic */ g76 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public p76(LaunchActivity launchActivity, g76 g76Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = g76Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // mi7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            dk.r0((e) k10.g(1, launchActivity.e0), null, kh6.M0(2131748813, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // mi7
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            mf4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        kw1 kw1Var = new kw1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            kw1Var.c6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).S(kw1Var);
    }
}
