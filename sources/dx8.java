// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dx8 extends ue9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ dx8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // ue9
    public final void a(RecyclerView recyclerView, int i) {
        View m;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    ul.v1(profileActivity.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ul.v1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.G0 && i != 2) {
                    profileActivity.G0 = false;
                }
                if (i == 0 && !profileActivity.G1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.K3(m, 0.0f);
                }
                hta htaVar = profileActivity.U0;
                if (htaVar != null) {
                    boolean z = i != 0;
                    profileActivity.z1 = z;
                    htaVar.setEnabled((z || profileActivity.q2) ? false : true);
                }
                vw8 vw8Var = profileActivity.O;
                boolean z2 = profileActivity.a.J1;
                vw8Var.getClass();
                break;
        }
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                uk5 uk5Var = profileActivity.X;
                if (uk5Var != null) {
                    uk5Var.f(true);
                }
                profileActivity.L1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.y4 - 8) {
                    profileActivity.h2(false);
                }
                vw8 vw8Var = profileActivity.O;
                vw8Var.setPinnedToTop(vw8Var.getY() <= 0.0f);
                profileActivity.T3();
                break;
        }
    }
}
