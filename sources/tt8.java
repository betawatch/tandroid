// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tt8 extends kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ tt8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        View m;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    hl.u1(profileActivity.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    hl.u1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.G0 && i != 2) {
                    profileActivity.G0 = false;
                }
                if (i == 0 && !profileActivity.G1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.z3(m, 0.0f);
                }
                kpa kpaVar = profileActivity.U0;
                if (kpaVar != null) {
                    boolean z = i != 0;
                    profileActivity.z1 = z;
                    kpaVar.setEnabled((z || profileActivity.q2) ? false : true);
                }
                vu8 vu8Var = profileActivity.O;
                boolean z2 = profileActivity.a.J1;
                vu8Var.getClass();
                break;
        }
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                ni5 ni5Var = profileActivity.X;
                if (ni5Var != null) {
                    ni5Var.f(true);
                }
                profileActivity.F1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.y4 - 8) {
                    profileActivity.Z1(false);
                }
                vu8 vu8Var = profileActivity.O;
                vu8Var.setPinnedToTop(vu8Var.getY() <= 0.0f);
                profileActivity.I3();
                break;
        }
    }
}
