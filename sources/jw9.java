// default package

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class jw9 extends lw9 {
    public final /* synthetic */ TLRPC.User b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw9(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override // lw9
    public final String b() {
        return cec.r(this.b);
    }

    @Override // lw9
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id != pdc.h(pdc.t0).e()) {
            eVar.presentFragment(ProfileActivity.P2(user.id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        bundle.putBoolean("my_profile", true);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    @Override // lw9
    public final void d(ImageReceiver imageReceiver) {
        rb0 rb0Var = new rb0((kqb) null);
        TLRPC.User user = this.b;
        rb0Var.q(user);
        imageReceiver.U(user, rb0Var, null);
    }
}
