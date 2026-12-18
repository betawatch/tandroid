// default package

import android.graphics.RectF;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p59 implements jr7, xx2 {
    public final /* synthetic */ ProfileActivity a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ p59(ProfileActivity profileActivity, TLRPC.User user) {
        this.a = profileActivity;
        this.b = user;
    }

    @Override // xx2
    public final void b() {
        RectF rectF = ProfileActivity.v7;
        this.a.Z2(this.b);
    }

    @Override // jr7
    public final void m(boolean z) {
        RectF rectF = ProfileActivity.v7;
        ProfileActivity profileActivity = this.a;
        if (profileActivity.getParentLayout() != null) {
            List fragmentStack = profileActivity.getParentLayout().getFragmentStack();
            if (((fragmentStack == null || fragmentStack.size() < 2) ? null : (e) fr1.n(2, fragmentStack)) instanceof zw1) {
                ((ActionBarLayout) profileActivity.getParentLayout()).Z(fragmentStack.size() - 2);
            }
        }
        profileActivity.Q1 = true;
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(v18.L2, Long.valueOf(profileActivity.l1), this.b, profileActivity.I2, Boolean.valueOf(z));
    }
}
