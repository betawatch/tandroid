// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class l86 implements aj7 {
    public final /* synthetic */ a86 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public l86(LaunchActivity launchActivity, a86 a86Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = a86Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // aj7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            dk.r0((e) o40.h(1, launchActivity.e0), null, ii6.M0(2131748796, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // aj7
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            cg4.g(e, true);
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
