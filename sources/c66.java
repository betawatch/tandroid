// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c66 implements zg7 {
    public final /* synthetic */ oh5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public c66(LaunchActivity launchActivity, oh5 oh5Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = oh5Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // zg7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            rj.r0((e) a10.g(1, launchActivity.e0), null, ag6.M0(2131748821, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // zg7
    public final void l(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            ef4.g(e, true);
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
