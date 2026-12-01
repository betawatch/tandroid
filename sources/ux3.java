// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ux3 extends f04 {
    public final /* synthetic */ xx3 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux3(xx3 xx3Var, Context context, atb atbVar) {
        super(context, atbVar, false, false, false, true, 0, null, etb.v0(etb.v6, atbVar), false);
        this.g0 = xx3Var;
    }

    @Override // f04
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        ay3 ay3Var;
        xx3 xx3Var = this.g0;
        nx3 nx3Var = xx3Var.b;
        wx3 wx3Var = xx3Var.c;
        by3 by3Var = xx3Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (by3Var != null && (ay3Var = by3Var.h) != null) {
            if (ay3Var.getSelectedCategory() != null) {
                int i4 = nx3.q3;
                nx3Var.F1(0, 0);
                by3Var.h.O1(null);
            }
            by3Var.h.M1();
            by3Var.b();
        }
        if (wx3Var != null) {
            wx3Var.D(null);
        }
        while (true) {
            if (i3 >= wx3Var.E.size()) {
                i2 = -1;
                break;
            }
            i2 = wx3Var.E.keyAt(i3);
            if (wx3Var.E.valueAt(i3) == i) {
                break;
            }
            i3++;
        }
        if (i2 >= 0) {
            float f = xx3Var.n;
            if (f >= 0.0f) {
                paddingTop = nx3Var.getPaddingTop();
            } else {
                f = xx3Var.b();
                xx3Var.n = f;
                paddingTop = nx3Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - gl.M(102.0f);
            int i5 = nx3.q3;
            nx3Var.F1(i2, M);
        }
        return true;
    }
}
