// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class se6 implements zp7 {
    public final /* synthetic */ hc6 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public se6(LaunchActivity launchActivity, hc6 hc6Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = hc6Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // zp7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            dl.r0((e) w50.g(1, launchActivity.h0), null, qo6.M0(2131748717, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // zp7
    public final void b() {
        try {
            this.a.run();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        rx1 rx1Var = new rx1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            rx1Var.h6 = chatInvite;
        }
        ((ActionBarLayout) this.e.O()).S(rx1Var);
    }
}
