// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class p09 implements q7, i80 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ p09(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // i80
    public final void I() {
        this.a.presentFragment(new f80());
        dismiss();
    }

    @Override // q7
    public final void N() {
        RectF rectF = ProfileActivity.g7;
        g5a.d(new ys8(this.a, (byte) 5));
    }

    @Override // i80
    public final void dismiss() {
        this.a.T0.U(null, null);
    }

    @Override // i80
    public final void j(int i, int i2) {
        RectF rectF = ProfileActivity.g7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().Y4(i, a);
        if (profileActivity.w2 == null && profileActivity.v2 == null) {
            return;
        }
        UndoView undoView = profileActivity.M;
        TLRPC.User Z1 = profileActivity.getMessagesController().Z1(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.w2;
        undoView.k(a, i2, Z1, Integer.valueOf(userFull != null ? userFull.ttl_period : profileActivity.v2.ttl_period), null, null);
    }

    @Override // q7
    public final void e() {
    }
}
