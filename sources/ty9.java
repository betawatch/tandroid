// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ty9 extends vy9 {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ty9(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // vy9
    public final String b() {
        return ogc.r(this.b);
    }

    @Override // vy9
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != bgc.h(bgc.t0).e()) {
            eVar.presentFragment(ProfileActivity.P2(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // vy9
    public final void d(ImageReceiver imageReceiver) {
        bc0 bc0Var = new bc0((ysb) null);
        TLRPC.User user = this.b;
        bc0Var.q(user);
        imageReceiver.U(user, bc0Var, null);
    }
}
