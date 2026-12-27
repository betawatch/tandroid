// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qe6 implements lp7 {
    public final /* synthetic */ fc6 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public qe6(LaunchActivity launchActivity, fc6 fc6Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = fc6Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // lp7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            dl.r0((e) w50.g(1, launchActivity.h0), null, oo6.M0(2131748717, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // lp7
    public final void b() {
        try {
            this.a.run();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        qx1 qx1Var = new qx1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            qx1Var.h6 = chatInvite;
        }
        ((ActionBarLayout) this.e.O()).S(qx1Var);
    }
}
