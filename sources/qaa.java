// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class qaa extends saa {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qaa(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // saa
    public final String b() {
        return muc.r(this.b);
    }

    @Override // saa
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != ztc.h(ztc.w0).e()) {
            eVar.presentFragment(ProfileActivity.i3(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // saa
    public final void d(ImageReceiver imageReceiver) {
        ld0 ld0Var = new ld0((f6c) null);
        TLRPC.User user = this.b;
        ld0Var.q(user);
        imageReceiver.T(user, ld0Var, null);
    }
}
