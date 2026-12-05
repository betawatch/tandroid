// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rw8 extends g96 {
    public final /* synthetic */ ProfileActivity I;

    public rw8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // g96, fe9
    public final int n0(int i, dj2 dj2Var, re9 re9Var) {
        ProfileActivity profileActivity = this.I;
        View m = profileActivity.c.m(0);
        if (m != null && !profileActivity.G0) {
            int top = m.getTop() - profileActivity.d2();
            if (profileActivity.p2) {
                if (i >= top) {
                    profileActivity.p2 = false;
                    i = top;
                } else if (profileActivity.a.getScrollState() == 1 && !profileActivity.q2) {
                    i /= 2;
                }
            } else if (top > i) {
                if (!profileActivity.o0.Y0.isEmpty() && profileActivity.f0.getImageReceiver().E() && !pl.C1() && ((!profileActivity.o2 && !pl.Q1()) || profileActivity.J0)) {
                    profileActivity.p2 = profileActivity.K2 == null;
                }
                i = top;
            }
        }
        if (!profileActivity.O1 || profileActivity.a.Q0) {
            return super.n0(i, dj2Var, re9Var);
        }
        return 0;
    }

    @Override // g96, fe9
    public final boolean x0() {
        return this.I.r0 != null;
    }

    @Override // g96
    public final void y0(re9 re9Var, int[] iArr) {
        super.y0(re9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.a7;
        iArr[0] = Math.max(i, this.I.c2());
    }
}
