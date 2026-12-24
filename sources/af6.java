// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class af6 implements eq7 {
    public final /* synthetic */ pc6 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public af6(LaunchActivity launchActivity, pc6 pc6Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = pc6Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // eq7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            el.r0((e) y50.g(1, launchActivity.h0), null, xo6.M0(2131748714, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // eq7
    public final void f(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        yx1 yx1Var = new yx1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            yx1Var.g6 = chatInvite;
        }
        ((ActionBarLayout) this.e.O()).S(yx1Var);
    }
}
