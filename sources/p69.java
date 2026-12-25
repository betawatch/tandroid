// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p69 extends lo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ p69(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // lo9
    public final void a(RecyclerView recyclerView, int i) {
        View m;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    cn.x1(profileActivity.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    cn.x1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.J0 && i != 2) {
                    profileActivity.J0 = false;
                }
                if (i == 0 && !profileActivity.J1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.X3(m, 0.0f);
                }
                c4b c4bVar = profileActivity.X0;
                if (c4bVar != null) {
                    boolean z = i != 0;
                    profileActivity.C1 = z;
                    c4bVar.setEnabled((z || profileActivity.t2) ? false : true);
                }
                g69 g69Var = profileActivity.R;
                boolean z2 = profileActivity.a.M1;
                g69Var.getClass();
                break;
        }
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                ss5 ss5Var = profileActivity.a0;
                if (ss5Var != null) {
                    ss5Var.f(true);
                }
                profileActivity.T1();
                if (profileActivity.F1 != null && !profileActivity.G1 && profileActivity.c.M0() > profileActivity.G4 - 8) {
                    profileActivity.n2(false);
                }
                g69 g69Var = profileActivity.R;
                g69Var.setPinnedToTop(g69Var.getY() <= 0.0f);
                profileActivity.g4();
                break;
        }
    }
}
