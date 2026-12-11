// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l76 implements zh7 {
    public final /* synthetic */ b76 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public l76(LaunchActivity launchActivity, b76 b76Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = b76Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // zh7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            ck.r0((e) j10.g(1, launchActivity.e0), null, jh6.M0(2131748805, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // zh7
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        hw1 hw1Var = new hw1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            hw1Var.c6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).R(hw1Var);
    }
}
