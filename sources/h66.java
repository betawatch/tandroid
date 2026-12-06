// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h66 implements fh7 {
    public final /* synthetic */ uh5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public h66(LaunchActivity launchActivity, uh5 uh5Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = uh5Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // fh7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            xj.r0((e) f10.g(1, launchActivity.e0), null, fg6.M0(2131748822, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // fh7
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            if4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        gw1 gw1Var = new gw1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            gw1Var.c6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).S(gw1Var);
    }
}
