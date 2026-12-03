// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
        pc0 pc0Var = new pc0((stb) null);
        TLRPC.User user = this.b;
        pc0Var.q(user);
        imageReceiver.U(user, pc0Var, null);
    }
}
