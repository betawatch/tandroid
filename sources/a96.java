// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class a96 implements ek7 {
    public final /* synthetic */ n86 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public a96(LaunchActivity launchActivity, n86 n86Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = n86Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // ek7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            dk.r0((e) o40.h(1, launchActivity.e0), null, wi6.M0(2131748747, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // ek7
    public final void e() {
        try {
            this.a.run();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        zv1 zv1Var = new zv1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            zv1Var.d6 = chatInvite;
        }
        ((ActionBarLayout) this.e.O()).R(zv1Var);
    }
}
