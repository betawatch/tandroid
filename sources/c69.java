// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c69 implements q7, r90 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ c69(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // r90
    public final void dismiss() {
        this.a.W0.U(null, null);
    }

    @Override // q7
    public final void f() {
        RectF rectF = ProfileActivity.o7;
        jba.d(new hy8(this.a, (byte) 5));
    }

    @Override // r90
    public final void o(int i, int i2) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().c5(i, a);
        if (profileActivity.z2 == null && profileActivity.y2 == null) {
            return;
        }
        UndoView undoView = profileActivity.P;
        TLRPC.User b2 = profileActivity.getMessagesController().b2(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.z2;
        undoView.k(a, i2, b2, Integer.valueOf(userFull != null ? userFull.ttl_period : profileActivity.y2.ttl_period), null, null);
    }

    @Override // r90
    public final void r() {
        this.a.presentFragment(new o90());
        dismiss();
    }

    @Override // q7
    public final void d() {
    }
}
