// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ks8 extends da9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ ks8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // da9
    public final void a(RecyclerView recyclerView, int i) {
        View m;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    gl.u1(profileActivity.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    gl.u1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.G0 && i != 2) {
                    profileActivity.G0 = false;
                }
                if (i == 0 && !profileActivity.G1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.z3(m, 0.0f);
                }
                doa doaVar = profileActivity.U0;
                if (doaVar != null) {
                    boolean z = i != 0;
                    profileActivity.z1 = z;
                    doaVar.setEnabled((z || profileActivity.q2) ? false : true);
                }
                mt8 mt8Var = profileActivity.O;
                boolean z2 = profileActivity.a.J1;
                mt8Var.getClass();
                break;
        }
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                jh5 jh5Var = profileActivity.X;
                if (jh5Var != null) {
                    jh5Var.f(true);
                }
                profileActivity.F1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.y4 - 8) {
                    profileActivity.Z1(false);
                }
                mt8 mt8Var = profileActivity.O;
                mt8Var.setPinnedToTop(mt8Var.getY() <= 0.0f);
                profileActivity.I3();
                break;
        }
    }
}
