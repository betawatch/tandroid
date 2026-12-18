// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sd6 implements to7 {
    public final /* synthetic */ xb6 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public sd6(LaunchActivity launchActivity, xb6 xb6Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = xb6Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // to7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            ek.r0((e) y40.g(1, launchActivity.h0), null, on6.M0(2131748760, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // to7
    public final void i(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        zw1 zw1Var = new zw1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            zw1Var.f6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).R(zw1Var);
    }
}
