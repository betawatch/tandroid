// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h69 implements q7, t90 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ h69(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // t90
    public final void dismiss() {
        this.a.W0.U(null, null);
    }

    @Override // t90
    public final void f(int i, int i2) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().b5(i, a);
        if (profileActivity.z2 == null && profileActivity.y2 == null) {
            return;
        }
        UndoView undoView = profileActivity.P;
        TLRPC.User b2 = profileActivity.getMessagesController().b2(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.z2;
        undoView.k(a, i2, b2, Integer.valueOf(userFull != null ? userFull.ttl_period : profileActivity.y2.ttl_period), null, null);
    }

    @Override // t90
    public final void l() {
        this.a.presentFragment(new q90());
        dismiss();
    }

    @Override // q7
    public final void t() {
        RectF rectF = ProfileActivity.o7;
        qba.d(new my8(this.a, (byte) 5));
    }

    @Override // q7
    public final void q() {
    }
}
