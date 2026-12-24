// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class u4a extends w4a {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4a(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // w4a
    public final String b() {
        return moc.r(this.b);
    }

    @Override // w4a
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != znc.h(znc.t0).e()) {
            eVar.presentFragment(ProfileActivity.d3(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // w4a
    public final void d(ImageReceiver imageReceiver) {
        ad0 ad0Var = new ad0((k0c) null);
        TLRPC.User user = this.b;
        ad0Var.q(user);
        imageReceiver.S(user, ad0Var, null);
    }
}
