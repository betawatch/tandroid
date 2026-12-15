// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class az8 extends nb6 {
    public final /* synthetic */ ProfileActivity I;

    public az8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // nb6, pg9
    public final int n0(int i, yj2 yj2Var, bh9 bh9Var) {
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
            return super.n0(i, yj2Var, bh9Var);
        }
        return 0;
    }

    @Override // nb6, pg9
    public final boolean x0() {
        return this.I.r0 != null;
    }

    @Override // nb6
    public final void y0(bh9 bh9Var, int[] iArr) {
        super.y0(bh9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.s7;
        iArr[0] = Math.max(i, this.I.m2());
    }
}
