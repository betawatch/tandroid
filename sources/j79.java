// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class j79 extends fp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ j79(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // fp9
    public final void a(RecyclerView recyclerView, int i) {
        View m;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    an.x1(profileActivity.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    an.x1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.J0 && i != 2) {
                    profileActivity.J0 = false;
                }
                if (i == 0 && !profileActivity.J1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.X3(m, 0.0f);
                }
                u4b u4bVar = profileActivity.X0;
                if (u4bVar != null) {
                    boolean z = i != 0;
                    profileActivity.C1 = z;
                    u4bVar.setEnabled((z || profileActivity.t2) ? false : true);
                }
                a79 a79Var = profileActivity.R;
                boolean z2 = profileActivity.a.M1;
                a79Var.getClass();
                break;
        }
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                ns5 ns5Var = profileActivity.a0;
                if (ns5Var != null) {
                    ns5Var.f(true);
                }
                profileActivity.T1();
                if (profileActivity.F1 != null && !profileActivity.G1 && profileActivity.c.M0() > profileActivity.G4 - 8) {
                    profileActivity.n2(false);
                }
                a79 a79Var = profileActivity.R;
                a79Var.setPinnedToTop(a79Var.getY() <= 0.0f);
                profileActivity.g4();
                break;
        }
    }
}
