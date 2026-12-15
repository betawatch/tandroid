// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class az8 implements q7, i80 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ az8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // q7
    public final void B() {
        RectF rectF = ProfileActivity.s7;
        m3a.d(new ir8(this.a, (byte) 5));
    }

    @Override // i80
    public final void dismiss() {
        this.a.T0.U(null, null);
    }

    @Override // i80
    public final void v(int i, int i2) {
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

    @Override // i80
    public final void w() {
        this.a.presentFragment(new f80());
        dismiss();
    }

    @Override // q7
    public final void m() {
    }
}
