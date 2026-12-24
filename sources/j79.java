// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class j79 extends di6 {
    public final /* synthetic */ ProfileActivity I;

    public j79(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // di6, gp9
    public final int n0(int i, em2 em2Var, sp9 sp9Var) {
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
            return super.n0(i, em2Var, sp9Var);
        }
        return 0;
    }

    @Override // di6, gp9
    public final boolean x0() {
        return this.I.u0 != null;
    }

    @Override // di6
    public final void y0(sp9 sp9Var, int[] iArr) {
        super.y0(sp9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.o7;
        iArr[0] = Math.max(i, this.I.q2());
    }
}
