// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dz8 extends qb6 {
    public final /* synthetic */ ProfileActivity I;

    public dz8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // qb6, sg9
    public final int n0(int i, yj2 yj2Var, eh9 eh9Var) {
        ProfileActivity profileActivity = this.I;
        View m = profileActivity.c.m(0);
        if (m != null && !profileActivity.G0) {
            int top = m.getTop() - profileActivity.o2();
            if (profileActivity.p2) {
                if (i >= top) {
                    profileActivity.p2 = false;
                    i = top;
                } else if (profileActivity.a.getScrollState() == 1 && !profileActivity.q2) {
                    i /= 2;
                }
            } else if (top > i) {
                if (!profileActivity.o0.Y0.isEmpty() && profileActivity.f0.getImageReceiver().E() && !bm.D1() && ((!profileActivity.o2 && !bm.R1()) || profileActivity.J0)) {
                    profileActivity.p2 = profileActivity.K2 == null;
                }
                i = top;
            }
        }
        if (!profileActivity.O1 || profileActivity.a.Q0) {
            return super.n0(i, yj2Var, eh9Var);
        }
        return 0;
    }

    @Override // qb6, sg9
    public final boolean x0() {
        return this.I.r0 != null;
    }

    @Override // qb6
    public final void y0(eh9 eh9Var, int[] iArr) {
        super.y0(eh9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.s7;
        iArr[0] = Math.max(i, this.I.m2());
    }
}
