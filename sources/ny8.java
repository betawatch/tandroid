// default package

import android.graphics.RectF;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ny8 implements o7, b90 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ ny8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // o7
    public final void O() {
        RectF rectF = ProfileActivity.o7;
        q2a.d(new xq8(this.a, (byte) 5));
    }

    @Override // b90
    public final void dismiss() {
        this.a.W0.U(null, null);
    }

    @Override // b90
    public final void x(int i, int i2) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().c5(i, a);
        if (profileActivity.z2 == null && profileActivity.y2 == null) {
            return;
        }
        UndoView undoView = profileActivity.P;
        qzc b2 = profileActivity.getMessagesController().b2(Long.valueOf(a));
        rzc rzcVar = profileActivity.z2;
        undoView.k(a, i2, b2, Integer.valueOf(rzcVar != null ? rzcVar.ttl_period : profileActivity.y2.ttl_period), null, null);
    }

    @Override // b90
    public final void z() {
        this.a.presentFragment(new y80());
        dismiss();
    }

    @Override // o7
    public final void m() {
    }
}
