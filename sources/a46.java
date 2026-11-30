// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a46 implements te7 {
    public final /* synthetic */ qi5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public a46(LaunchActivity launchActivity, qi5 qi5Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = qi5Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // te7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            jj.r0((e) b00.g(1, launchActivity.e0), null, xd6.M0(2131748821, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // te7
    public final void l(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        cv1 cv1Var = new cv1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            cv1Var.c6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).S(cv1Var);
    }
}
