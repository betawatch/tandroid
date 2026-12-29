// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class j09 extends xb6 {
    public final /* synthetic */ ProfileActivity I;

    public j09(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // xb6, nh9
    public final int n0(int i, jj2 jj2Var, zh9 zh9Var) {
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
                if (!profileActivity.r0.b1.isEmpty() && profileActivity.i0.getImageReceiver().D() && !nm.E1() && ((!profileActivity.r2 && !nm.S1()) || profileActivity.M0)) {
                    profileActivity.s2 = profileActivity.N2 == null;
                }
                i = top;
            }
        }
        if (!profileActivity.R1 || profileActivity.a.T0) {
            return super.n0(i, jj2Var, zh9Var);
        }
        return 0;
    }

    @Override // xb6, nh9
    public final boolean x0() {
        return this.I.u0 != null;
    }

    @Override // xb6
    public final void y0(zh9 zh9Var, int[] iArr) {
        super.y0(zh9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.o7;
        iArr[0] = Math.max(i, this.I.q2());
    }
}
