// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class jz9 extends lz9 {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz9(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // lz9
    public final String b() {
        return lhc.r(this.b);
    }

    @Override // lz9
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != xgc.h(xgc.t0).e()) {
            eVar.presentFragment(ProfileActivity.Q2(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // lz9
    public final void d(ImageReceiver imageReceiver) {
        oc0 oc0Var = new oc0((rtb) null);
        TLRPC.User user = this.b;
        oc0Var.q(user);
        imageReceiver.U(user, oc0Var, null);
    }
}
