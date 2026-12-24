// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class s09 extends cc6 {
    public final /* synthetic */ ProfileActivity I;

    public s09(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // cc6, ni9
    public final int n0(int i, yj2 yj2Var, zi9 zi9Var) {
        ProfileActivity profileActivity = this.I;
        View m = profileActivity.c.m(0);
        if (m != null && !profileActivity.G0) {
            int top = m.getTop() - profileActivity.j2();
            if (profileActivity.p2) {
                if (i >= top) {
                    profileActivity.p2 = false;
                    i = top;
                } else if (profileActivity.a.getScrollState() == 1 && !profileActivity.q2) {
                    i /= 2;
                }
            } else if (top > i) {
                if (!profileActivity.o0.Y0.isEmpty() && profileActivity.f0.getImageReceiver().D() && !bm.E1() && ((!profileActivity.o2 && !bm.S1()) || profileActivity.J0)) {
                    profileActivity.p2 = profileActivity.K2 == null;
                }
                i = top;
            }
        }
        if (!profileActivity.O1 || profileActivity.a.Q0) {
            return super.n0(i, yj2Var, zi9Var);
        }
        return 0;
    }

    @Override // cc6, ni9
    public final boolean x0() {
        return this.I.r0 != null;
    }

    @Override // cc6
    public final void y0(zi9 zi9Var, int[] iArr) {
        super.y0(zi9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.g7;
        iArr[0] = Math.max(i, this.I.i2());
    }
}
