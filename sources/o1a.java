// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class o1a extends q1a {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1a(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // q1a
    public final String b() {
        return rjc.r(this.b);
    }

    @Override // q1a
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != djc.h(djc.t0).e()) {
            eVar.presentFragment(ProfileActivity.b3(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // q1a
    public final void d(ImageReceiver imageReceiver) {
        zc0 zc0Var = new zc0((ewb) null);
        TLRPC.User user = this.b;
        zc0Var.q(user);
        imageReceiver.U(user, zc0Var, null);
    }
}
