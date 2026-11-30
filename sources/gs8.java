// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gs8 extends a66 {
    public final /* synthetic */ ProfileActivity I;

    public gs8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // a66, y99
    public final int n0(int i, wh2 wh2Var, ka9 ka9Var) {
        ProfileActivity profileActivity = this.I;
        View m = profileActivity.c.m(0);
        if (m != null && !profileActivity.G0) {
            int top = m.getTop() - profileActivity.c2();
            if (profileActivity.p2) {
                if (i >= top) {
                    profileActivity.p2 = false;
                    i = top;
                } else if (profileActivity.a.getScrollState() == 1 && !profileActivity.q2) {
                    i /= 2;
                }
            } else if (top > i) {
                if (!profileActivity.o0.Y0.isEmpty() && profileActivity.f0.getImageReceiver().E() && !gl.B1() && ((!profileActivity.o2 && !gl.P1()) || profileActivity.J0)) {
                    profileActivity.p2 = profileActivity.K2 == null;
                }
                i = top;
            }
        }
        if (!profileActivity.O1 || profileActivity.a.Q0) {
            return super.n0(i, wh2Var, ka9Var);
        }
        return 0;
    }

    @Override // a66, y99
    public final boolean x0() {
        return this.I.r0 != null;
    }

    @Override // a66
    public final void y0(ka9 ka9Var, int[] iArr) {
        super.y0(ka9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.Z6;
        iArr[0] = Math.max(i, this.I.b2());
    }
}
