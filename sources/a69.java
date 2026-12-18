// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a69 extends sn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ a69(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // sn9
    public final void a(RecyclerView recyclerView, int i) {
        View m;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    cm.w1(profileActivity.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    cm.w1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.J0 && i != 2) {
                    profileActivity.J0 = false;
                }
                if (i == 0 && !profileActivity.J1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.S3(m, 0.0f);
                }
                g3b g3bVar = profileActivity.X0;
                if (g3bVar != null) {
                    boolean z = i != 0;
                    profileActivity.C1 = z;
                    g3bVar.setEnabled((z || profileActivity.t2) ? false : true);
                }
                s59 s59Var = profileActivity.R;
                boolean z2 = profileActivity.a.M1;
                s59Var.getClass();
                break;
        }
    }

    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                pr5 pr5Var = profileActivity.a0;
                if (pr5Var != null) {
                    pr5Var.f(true);
                }
                profileActivity.T1();
                if (profileActivity.F1 != null && !profileActivity.G1 && profileActivity.c.M0() > profileActivity.B4 - 8) {
                    profileActivity.p2(false);
                }
                s59 s59Var = profileActivity.R;
                s59Var.setPinnedToTop(s59Var.getY() <= 0.0f);
                profileActivity.b4();
                break;
        }
    }
}
