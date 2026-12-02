// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class uy9 extends wy9 {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy9(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // wy9
    public final String b() {
        return rgc.r(this.b);
    }

    @Override // wy9
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != dgc.h(dgc.t0).e()) {
            eVar.presentFragment(ProfileActivity.Q2(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // wy9
    public final void d(ImageReceiver imageReceiver) {
        bc0 bc0Var = new bc0((atb) null);
        TLRPC.User user = this.b;
        bc0Var.q(user);
        imageReceiver.U(user, bc0Var, null);
    }
}
