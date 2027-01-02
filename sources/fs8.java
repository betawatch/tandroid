// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fs8 extends h66 {
    public final /* synthetic */ ProfileActivity I;

    public fs8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // h66, k89
    public final int n0(int i, bh2 bh2Var, w89 w89Var) {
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
            return super.n0(i, bh2Var, w89Var);
        }
        return 0;
    }

    @Override // h66, k89
    public final boolean x0() {
        return this.I.u0 != null;
    }

    @Override // h66
    public final void y0(w89 w89Var, int[] iArr) {
        super.y0(w89Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.o7;
        iArr[0] = Math.max(i, this.I.q2());
    }
}
