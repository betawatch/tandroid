// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class kv8 extends w86 {
    public final /* synthetic */ ProfileActivity I;

    public kv8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override // w86, ad9
    public final int n0(int i, ej2 ej2Var, md9 md9Var) {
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
            return super.n0(i, ej2Var, md9Var);
        }
        return 0;
    }

    @Override // w86, ad9
    public final boolean x0() {
        return this.I.r0 != null;
    }

    @Override // w86
    public final void y0(md9 md9Var, int[] iArr) {
        super.y0(md9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.a7;
        iArr[0] = Math.max(i, this.I.c2());
    }
}
