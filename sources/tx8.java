// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tx8 implements q7, h80 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ tx8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // q7
    public final void V() {
        RectF rectF = ProfileActivity.s7;
        a2a.d(new cq8(this.a, (byte) 5));
    }

    @Override // h80
    public final void dismiss() {
        this.a.T0.U(null, null);
    }

    @Override // h80
    public final void p(int i, int i2) {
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

    @Override // h80
    public final void v() {
        this.a.presentFragment(new e80());
        dismiss();
    }

    @Override // q7
    public final void u() {
    }
}
