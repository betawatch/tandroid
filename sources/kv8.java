// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class kv8 extends v86 {
    public final /* synthetic */ ProfileActivity I;

    public kv8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // v86, ad9
    public final int n0(int i, dj2 dj2Var, md9 md9Var) {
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
                if (!profileActivity.o0.Y0.isEmpty() && profileActivity.f0.getImageReceiver().E() && !ol.B1() && ((!profileActivity.o2 && !ol.P1()) || profileActivity.J0)) {
                    profileActivity.p2 = profileActivity.K2 == null;
                }
                i = top;
            }
        }
        if (!profileActivity.O1 || profileActivity.a.Q0) {
            return super.n0(i, dj2Var, md9Var);
        }
        return 0;
    }

    @Override // v86, ad9
    public final boolean x0() {
        return this.I.r0 != null;
    }

    @Override // v86
    public final void y0(md9 md9Var, int[] iArr) {
        super.y0(md9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.Z6;
        iArr[0] = Math.max(i, this.I.c2());
    }
}
