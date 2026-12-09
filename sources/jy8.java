// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jy8 extends yf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ jy8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // yf9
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
                    profileActivity.K3(m, 0.0f);
                }
                eua euaVar = profileActivity.U0;
                if (euaVar != null) {
                    boolean z = i != 0;
                    profileActivity.z1 = z;
                    euaVar.setEnabled((z || profileActivity.q2) ? false : true);
                }
                by8 by8Var = profileActivity.O;
                boolean z2 = profileActivity.a.J1;
                by8Var.getClass();
                break;
        }
    }

    @Override // yf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                yl5 yl5Var = profileActivity.X;
                if (yl5Var != null) {
                    yl5Var.f(true);
                }
                profileActivity.L1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.y4 - 8) {
                    profileActivity.h2(false);
                }
                by8 by8Var = profileActivity.O;
                by8Var.setPinnedToTop(by8Var.getY() <= 0.0f);
                profileActivity.T3();
                break;
        }
    }
}
