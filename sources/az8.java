// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class az8 extends rg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ az8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // rg9
    public final void a(RecyclerView recyclerView, int i) {
        View m;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(profileActivity.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    bm.w1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.G0 && i != 2) {
                    profileActivity.G0 = false;
                }
                if (i == 0 && !profileActivity.G1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.L3(m, 0.0f);
                }
                fva fvaVar = profileActivity.U0;
                if (fvaVar != null) {
                    boolean z = i != 0;
                    profileActivity.z1 = z;
                    fvaVar.setEnabled((z || profileActivity.q2) ? false : true);
                }
                sy8 sy8Var = profileActivity.O;
                boolean z2 = profileActivity.a.J1;
                sy8Var.getClass();
                break;
        }
    }

    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                sm5 sm5Var = profileActivity.X;
                if (sm5Var != null) {
                    sm5Var.f(true);
                }
                profileActivity.M1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.y4 - 8) {
                    profileActivity.i2(false);
                }
                sy8 sy8Var = profileActivity.O;
                sy8Var.setPinnedToTop(sy8Var.getY() <= 0.0f);
                profileActivity.U3();
                break;
        }
    }
}
