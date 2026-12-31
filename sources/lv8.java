// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lv8 extends hc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ lv8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // hc9
    public final void a(RecyclerView recyclerView, int i) {
        View m;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    pm.x1(profileActivity.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    pm.x1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.J0 && i != 2) {
                    profileActivity.J0 = false;
                }
                if (i == 0 && !profileActivity.J1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.X3(m, 0.0f);
                }
                woa woaVar = profileActivity.X0;
                if (woaVar != null) {
                    boolean z = i != 0;
                    profileActivity.C1 = z;
                    woaVar.setEnabled((z || profileActivity.t2) ? false : true);
                }
                dv8 dv8Var = profileActivity.R;
                boolean z2 = profileActivity.a.M1;
                dv8Var.getClass();
                break;
        }
    }

    @Override // hc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                wj5 wj5Var = profileActivity.a0;
                if (wj5Var != null) {
                    wj5Var.f(true);
                }
                profileActivity.T1();
                if (profileActivity.F1 != null && !profileActivity.G1 && profileActivity.c.M0() > profileActivity.G4 - 8) {
                    profileActivity.n2(false);
                }
                dv8 dv8Var = profileActivity.R;
                dv8Var.setPinnedToTop(dv8Var.getY() <= 0.0f);
                profileActivity.g4();
                break;
        }
    }
}
