// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l69 extends bi6 {
    public final /* synthetic */ ProfileActivity I;

    public l69(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // bi6, go9
    public final int n0(int i, cm2 cm2Var, so9 so9Var) {
        ProfileActivity profileActivity = this.I;
        View m = profileActivity.c.m(0);
        if (m != null && !profileActivity.J0) {
            int top = m.getTop() - profileActivity.r2();
            if (profileActivity.s2) {
                if (i >= top) {
                    profileActivity.s2 = false;
                    i = top;
                } else if (profileActivity.a.getScrollState() == 1 && !profileActivity.t2) {
                    i /= 2;
                }
            } else if (top > i) {
                if (!profileActivity.r0.b1.isEmpty() && profileActivity.i0.getImageReceiver().D() && !cn.E1() && ((!profileActivity.r2 && !cn.S1()) || profileActivity.M0)) {
                    profileActivity.s2 = profileActivity.N2 == null;
                }
                i = top;
            }
        }
        if (!profileActivity.R1 || profileActivity.a.T0) {
            return super.n0(i, cm2Var, so9Var);
        }
        return 0;
    }

    @Override // bi6, go9
    public final boolean x0() {
        return this.I.u0 != null;
    }

    @Override // bi6
    public final void y0(so9 so9Var, int[] iArr) {
        super.y0(so9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.o7;
        iArr[0] = Math.max(i, this.I.q2());
    }
}
