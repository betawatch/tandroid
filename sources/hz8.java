// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hz8 extends xg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ hz8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // xg9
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
                lva lvaVar = profileActivity.U0;
                if (lvaVar != null) {
                    boolean z = i != 0;
                    profileActivity.z1 = z;
                    lvaVar.setEnabled((z || profileActivity.q2) ? false : true);
                }
                zy8 zy8Var = profileActivity.O;
                boolean z2 = profileActivity.a.J1;
                zy8Var.getClass();
                break;
        }
    }

    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                xm5 xm5Var = profileActivity.X;
                if (xm5Var != null) {
                    xm5Var.f(true);
                }
                profileActivity.M1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.y4 - 8) {
                    profileActivity.i2(false);
                }
                zy8 zy8Var = profileActivity.O;
                zy8Var.setPinnedToTop(zy8Var.getY() <= 0.0f);
                profileActivity.U3();
                break;
        }
    }
}
