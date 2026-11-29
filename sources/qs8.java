// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qs8 extends v66 {
    public final /* synthetic */ ProfileActivity I;

    public qs8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // v66, ia9
    public final int n0(int i, vi2 vi2Var, ua9 ua9Var) {
        ProfileActivity profileActivity = this.I;
        View m = profileActivity.c.m(0);
        if (m != null && !profileActivity.G0) {
            int top = m.getTop() - profileActivity.e2();
            if (profileActivity.p2) {
                if (i >= top) {
                    profileActivity.p2 = false;
                    i = top;
                } else if (profileActivity.a.getScrollState() == 1 && !profileActivity.q2) {
                    i /= 2;
                }
            } else if (top > i) {
                if (!profileActivity.o0.Y0.isEmpty() && profileActivity.f0.getImageReceiver().E() && !hm.A1() && ((!profileActivity.o2 && !hm.O1()) || profileActivity.J0)) {
                    profileActivity.p2 = profileActivity.K2 == null;
                }
                i = top;
            }
        }
        if (!profileActivity.O1 || profileActivity.a.Q0) {
            return super.n0(i, vi2Var, ua9Var);
        }
        return 0;
    }

    @Override // v66, ia9
    public final boolean x0() {
        return this.I.r0 != null;
    }

    @Override // v66
    public final void y0(ua9 ua9Var, int[] iArr) {
        super.y0(ua9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.e7;
        iArr[0] = Math.max(i, this.I.d2());
    }
}
