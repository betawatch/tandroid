// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pt8 extends e76 {
    public final /* synthetic */ ProfileActivity I;

    public pt8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // e76, fb9
    public final int n0(int i, xh2 xh2Var, rb9 rb9Var) {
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
                if (!profileActivity.o0.Y0.isEmpty() && profileActivity.f0.getImageReceiver().E() && !hl.B1() && ((!profileActivity.o2 && !hl.P1()) || profileActivity.J0)) {
                    profileActivity.p2 = profileActivity.K2 == null;
                }
                i = top;
            }
        }
        if (!profileActivity.O1 || profileActivity.a.Q0) {
            return super.n0(i, xh2Var, rb9Var);
        }
        return 0;
    }

    @Override // e76, fb9
    public final boolean x0() {
        return this.I.r0 != null;
    }

    @Override // e76
    public final void y0(rb9 rb9Var, int[] iArr) {
        super.y0(rb9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.Z6;
        iArr[0] = Math.max(i, this.I.b2());
    }
}
