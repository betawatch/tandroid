// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f79 extends xh6 {
    public final /* synthetic */ ProfileActivity I;

    public f79(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // xh6, ap9
    public final int n0(int i, vl2 vl2Var, mp9 mp9Var) {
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
                if (!profileActivity.r0.b1.isEmpty() && profileActivity.i0.getImageReceiver().D() && !an.E1() && ((!profileActivity.r2 && !an.S1()) || profileActivity.M0)) {
                    profileActivity.s2 = profileActivity.N2 == null;
                }
                i = top;
            }
        }
        if (!profileActivity.R1 || profileActivity.a.T0) {
            return super.n0(i, vl2Var, mp9Var);
        }
        return 0;
    }

    @Override // xh6, ap9
    public final boolean x0() {
        return this.I.u0 != null;
    }

    @Override // xh6
    public final void y0(mp9 mp9Var, int[] iArr) {
        super.y0(mp9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.o7;
        iArr[0] = Math.max(i, this.I.q2());
    }
}
