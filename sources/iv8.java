// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class iv8 extends l86 {
    public final /* synthetic */ ProfileActivity I;

    public iv8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // l86, cc9
    public final int n0(int i, xh2 xh2Var, oc9 oc9Var) {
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
                if (!profileActivity.r0.b1.isEmpty() && profileActivity.i0.getImageReceiver().D() && !pm.E1() && ((!profileActivity.r2 && !pm.S1()) || profileActivity.M0)) {
                    profileActivity.s2 = profileActivity.N2 == null;
                }
                i = top;
            }
        }
        if (!profileActivity.R1 || profileActivity.a.T0) {
            return super.n0(i, xh2Var, oc9Var);
        }
        return 0;
    }

    @Override // l86, cc9
    public final boolean x0() {
        return this.I.u0 != null;
    }

    @Override // l86
    public final void y0(oc9 oc9Var, int[] iArr) {
        super.y0(oc9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.o7;
        iArr[0] = Math.max(i, this.I.q2());
    }
}
