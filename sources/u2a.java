// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class u2a extends w2a {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2a(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // w2a
    public final String b() {
        return klc.r(this.b);
    }

    @Override // w2a
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != wkc.h(wkc.t0).e()) {
            eVar.presentFragment(ProfileActivity.b3(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // w2a
    public final void d(ImageReceiver imageReceiver) {
        ad0 ad0Var = new ad0((rxb) null);
        TLRPC.User user = this.b;
        ad0Var.q(user);
        imageReceiver.U(user, ad0Var, null);
    }
}
