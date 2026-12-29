// default package

import android.graphics.RectF;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f09 implements o7, b90 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ f09(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // o7
    public final void O() {
        RectF rectF = ProfileActivity.o7;
        l4a.d(new ps8(this.a, (byte) 5));
    }

    @Override // b90
    public final void dismiss() {
        this.a.W0.V(null, null);
    }

    @Override // b90
    public final void x(int i, int i2) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().a5(i, a);
        if (profileActivity.z2 == null && profileActivity.y2 == null) {
            return;
        }
        UndoView undoView = profileActivity.P;
        k2d b2 = profileActivity.getMessagesController().b2(Long.valueOf(a));
        l2d l2dVar = profileActivity.z2;
        undoView.k(a, i2, b2, Integer.valueOf(l2dVar != null ? l2dVar.ttl_period : profileActivity.y2.ttl_period), null, null);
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
