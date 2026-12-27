// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g69 extends vh6 {
    public final /* synthetic */ ProfileActivity I;

    public g69(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // vh6, bo9
    public final int n0(int i, ul2 ul2Var, no9 no9Var) {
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
            return super.n0(i, ul2Var, no9Var);
        }
        return 0;
    }

    @Override // vh6, bo9
    public final boolean x0() {
        return this.I.u0 != null;
    }

    @Override // vh6
    public final void y0(no9 no9Var, int[] iArr) {
        super.y0(no9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.o7;
        iArr[0] = Math.max(i, this.I.q2());
    }
}
