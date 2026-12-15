// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class i86 implements wi7 {
    public final /* synthetic */ x76 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public i86(LaunchActivity launchActivity, x76 x76Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = x76Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // wi7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            dk.r0((e) o40.h(1, launchActivity.e0), null, fi6.M0(2131748796, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // wi7
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        gw1 gw1Var = new gw1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            gw1Var.c6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).R(gw1Var);
    }
}
