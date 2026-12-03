// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class t56 implements pg7 {
    public final /* synthetic */ pk5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public t56(LaunchActivity launchActivity, pk5 pk5Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = pk5Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // pg7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            rj.r0((e) a10.g(1, launchActivity.e0), null, qf6.M0(2131748821, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // pg7
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        cw1 cw1Var = new cw1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            cw1Var.c6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).S(cw1Var);
    }
}
