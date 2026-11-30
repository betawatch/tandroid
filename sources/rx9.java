// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class rx9 extends tx9 {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx9(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // tx9
    public final String b() {
        return jfc.r(this.b);
    }

    @Override // tx9
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != wec.h(wec.t0).e()) {
            eVar.presentFragment(ProfileActivity.P2(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // tx9
    public final void d(ImageReceiver imageReceiver) {
        rb0 rb0Var = new rb0((trb) null);
        TLRPC.User user = this.b;
        rb0Var.q(user);
        imageReceiver.U(user, rb0Var, null);
    }
}
