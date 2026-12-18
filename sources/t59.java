// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class t59 implements q7, t80 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ t59(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // q7
    public final void U() {
        RectF rectF = ProfileActivity.v7;
        cba.d(new zx8(this.a, (byte) 5));
    }

    @Override // t80
    public final void dismiss() {
        this.a.W0.U(null, null);
    }

    @Override // t80
    public final void e(int i, int i2) {
        RectF rectF = ProfileActivity.v7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().W4(i, a);
        if (profileActivity.z2 == null && profileActivity.y2 == null) {
            return;
        }
        UndoView undoView = profileActivity.P;
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.z2;
        undoView.k(a, i2, X1, Integer.valueOf(userFull != null ? userFull.ttl_period : profileActivity.y2.ttl_period), null, null);
    }

    @Override // t80
    public final void j() {
        this.a.presentFragment(new q80());
        dismiss();
    }

    @Override // q7
    public final void w() {
    }
}
