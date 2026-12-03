// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class kz9 extends mz9 {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz9(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // mz9
    public final String b() {
        return mhc.r(this.b);
    }

    @Override // mz9
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != ygc.h(ygc.t0).e()) {
            eVar.presentFragment(ProfileActivity.Q2(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // mz9
    public final void d(ImageReceiver imageReceiver) {
        oc0 oc0Var = new oc0((stb) null);
        TLRPC.User user = this.b;
        oc0Var.q(user);
        imageReceiver.U(user, oc0Var, null);
    }
}
