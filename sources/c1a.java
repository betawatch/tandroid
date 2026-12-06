// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class c1a extends e1a {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1a(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // e1a
    public final String b() {
        return ijc.r(this.b);
    }

    @Override // e1a
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != uic.h(uic.t0).e()) {
            eVar.presentFragment(ProfileActivity.a3(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // e1a
    public final void d(ImageReceiver imageReceiver) {
        uc0 uc0Var = new uc0((nvb) null);
        TLRPC.User user = this.b;
        uc0Var.q(user);
        imageReceiver.U(user, uc0Var, null);
    }
}
