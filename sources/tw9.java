// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class tw9 extends vw9 {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tw9(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // vw9
    public final String b() {
        return nec.r(this.b);
    }

    @Override // vw9
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != aec.h(aec.t0).e()) {
            eVar.presentFragment(ProfileActivity.S2(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // vw9
    public final void d(ImageReceiver imageReceiver) {
        rc0 rc0Var = new rc0((wqb) null);
        TLRPC.User user = this.b;
        rc0Var.q(user);
        imageReceiver.U(user, rc0Var, null);
    }
}
