// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fz8 extends vg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ fz8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // vg9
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
                jva jvaVar = profileActivity.U0;
                if (jvaVar != null) {
                    boolean z = i != 0;
                    profileActivity.z1 = z;
                    jvaVar.setEnabled((z || profileActivity.q2) ? false : true);
                }
                xy8 xy8Var = profileActivity.O;
                boolean z2 = profileActivity.a.J1;
                xy8Var.getClass();
                break;
        }
    }

    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                vm5 vm5Var = profileActivity.X;
                if (vm5Var != null) {
                    vm5Var.f(true);
                }
                profileActivity.M1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.y4 - 8) {
                    profileActivity.i2(false);
                }
                xy8 xy8Var = profileActivity.O;
                xy8Var.setPinnedToTop(xy8Var.getY() <= 0.0f);
                profileActivity.U3();
                break;
        }
    }
}
