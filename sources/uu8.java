// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class uu8 extends a86 {
    public final /* synthetic */ ProfileActivity I;

    public uu8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // a86, kc9
    public final int n0(int i, qi2 qi2Var, wc9 wc9Var) {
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
                if (!profileActivity.o0.Y0.isEmpty() && profileActivity.f0.getImageReceiver().E() && !gl.B1() && ((!profileActivity.o2 && !gl.P1()) || profileActivity.J0)) {
                    profileActivity.p2 = profileActivity.K2 == null;
                }
                i = top;
            }
        }
        if (!profileActivity.O1 || profileActivity.a.Q0) {
            return super.n0(i, qi2Var, wc9Var);
        }
        return 0;
    }

    @Override // a86, kc9
    public final boolean x0() {
        return this.I.r0 != null;
    }

    @Override // a86
    public final void y0(wc9 wc9Var, int[] iArr) {
        super.y0(wc9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.Z6;
        iArr[0] = Math.max(i, this.I.c2());
    }
}
