// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class a3a extends c3a {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3a(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // c3a
    public final String b() {
        return wlc.r(this.b);
    }

    @Override // c3a
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != ilc.h(ilc.t0).e()) {
            eVar.presentFragment(ProfileActivity.b3(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // c3a
    public final void d(ImageReceiver imageReceiver) {
        ad0 ad0Var = new ad0((cyb) null);
        TLRPC.User user = this.b;
        ad0Var.q(user);
        imageReceiver.U(user, ad0Var, null);
    }
}
