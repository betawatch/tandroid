// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class eca extends gca {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eca(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // gca
    public final String b() {
        return uwc.r(this.b);
    }

    @Override // gca
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != hwc.h(hwc.w0).e()) {
            eVar.presentFragment(ProfileActivity.m3(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // gca
    public final void d(ImageReceiver imageReceiver) {
        le0 le0Var = new le0((h8c) null);
        TLRPC.User user = this.b;
        le0Var.q(user);
        imageReceiver.T(user, le0Var, null);
    }
}
