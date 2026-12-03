// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nv8 extends ed9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ nv8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, int i) {
        View m;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    ol.u1(profileActivity.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ol.u1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.G0 && i != 2) {
                    profileActivity.G0 = false;
                }
                if (i == 0 && !profileActivity.G1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.A3(m, 0.0f);
                }
                hra hraVar = profileActivity.U0;
                if (hraVar != null) {
                    boolean z = i != 0;
                    profileActivity.z1 = z;
                    hraVar.setEnabled((z || profileActivity.q2) ? false : true);
                }
                pw8 pw8Var = profileActivity.O;
                boolean z2 = profileActivity.a.J1;
                pw8Var.getClass();
                break;
        }
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                ek5 ek5Var = profileActivity.X;
                if (ek5Var != null) {
                    ek5Var.f(true);
                }
                profileActivity.G1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.y4 - 8) {
                    profileActivity.a2(false);
                }
                pw8 pw8Var = profileActivity.O;
                pw8Var.setPinnedToTop(pw8Var.getY() <= 0.0f);
                profileActivity.J3();
                break;
        }
    }
}
