// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cy8 implements q7, h80 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ cy8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // h80
    public final void B() {
        this.a.presentFragment(new e80());
        dismiss();
    }

    @Override // q7
    public final void X() {
        RectF rectF = ProfileActivity.s7;
        j2a.d(new mq8(this.a, (byte) 5));
    }

    @Override // h80
    public final void dismiss() {
        this.a.T0.U(null, null);
    }

    @Override // h80
    public final void l(int i, int i2) {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().W4(i, a);
        if (profileActivity.w2 == null && profileActivity.v2 == null) {
            return;
        }
        UndoView undoView = profileActivity.M;
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.w2;
        undoView.k(a, i2, X1, Integer.valueOf(userFull != null ? userFull.ttl_period : profileActivity.v2.ttl_period), null, null);
    }

    @Override // q7
    public final void r() {
    }
}
