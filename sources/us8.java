// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class us8 extends na9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ us8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // na9
    public final void a(RecyclerView recyclerView, int i) {
        View m;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    hm.t1(profileActivity.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    hm.t1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.G0 && i != 2) {
                    profileActivity.G0 = false;
                }
                if (i == 0 && !profileActivity.G1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.D3(m, 0.0f);
                }
                moa moaVar = profileActivity.U0;
                if (moaVar != null) {
                    boolean z = i != 0;
                    profileActivity.z1 = z;
                    moaVar.setEnabled((z || profileActivity.q2) ? false : true);
                }
                vt8 vt8Var = profileActivity.O;
                boolean z2 = profileActivity.a.J1;
                vt8Var.getClass();
                break;
        }
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                ei5 ei5Var = profileActivity.X;
                if (ei5Var != null) {
                    ei5Var.f(true);
                }
                profileActivity.H1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.D4 - 8) {
                    profileActivity.b2(false);
                }
                vt8 vt8Var = profileActivity.O;
                vt8Var.setPinnedToTop(vt8Var.getY() <= 0.0f);
                profileActivity.M3();
                break;
        }
    }
}
