// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ay8 extends pf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ ay8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // pf9
    public final void a(RecyclerView recyclerView, int i) {
        View m;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    am.w1(profileActivity.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    am.w1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.G0 && i != 2) {
                    profileActivity.G0 = false;
                }
                if (i == 0 && !profileActivity.G1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.L3(m, 0.0f);
                }
                xta xtaVar = profileActivity.U0;
                if (xtaVar != null) {
                    boolean z = i != 0;
                    profileActivity.z1 = z;
                    xtaVar.setEnabled((z || profileActivity.q2) ? false : true);
                }
                sx8 sx8Var = profileActivity.O;
                boolean z2 = profileActivity.a.J1;
                sx8Var.getClass();
                break;
        }
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                xl5 xl5Var = profileActivity.X;
                if (xl5Var != null) {
                    xl5Var.f(true);
                }
                profileActivity.M1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.y4 - 8) {
                    profileActivity.i2(false);
                }
                sx8 sx8Var = profileActivity.O;
                sx8Var.setPinnedToTop(sx8Var.getY() <= 0.0f);
                profileActivity.U3();
                break;
        }
    }
}
