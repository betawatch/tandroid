// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sy8 extends tb6 {
    public final /* synthetic */ ProfileActivity I;

    public sy8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // tb6, vf9
    public final int n0(int i, ij2 ij2Var, hg9 hg9Var) {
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
            return super.n0(i, ij2Var, hg9Var);
        }
        return 0;
    }

    @Override // tb6, vf9
    public final boolean x0() {
        return this.I.u0 != null;
    }

    @Override // tb6
    public final void y0(hg9 hg9Var, int[] iArr) {
        super.y0(hg9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.o7;
        iArr[0] = Math.max(i, this.I.q2());
    }
}
