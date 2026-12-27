// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class j34 extends t54 {
    public final /* synthetic */ m34 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j34(m34 m34Var, Context context, bqd bqdVar) {
        super(context, bqdVar, false, false, false, true, 0, null, fqd.u0(fqd.p6, bqdVar), false);
        this.j0 = m34Var;
    }

    @Override // t54
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        p34 p34Var;
        m34 m34Var = this.j0;
        b34 b34Var = m34Var.b;
        l34 l34Var = m34Var.c;
        q34 q34Var = m34Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (q34Var != null && (p34Var = q34Var.h) != null) {
            if (p34Var.getSelectedCategory() != null) {
                int i4 = b34.r3;
                b34Var.I1(0, 0);
                q34Var.h.R1(null);
            }
            q34Var.h.P1();
            q34Var.b();
        }
        if (l34Var != null) {
            l34Var.D(null);
        }
        while (true) {
            if (i3 >= l34Var.H.size()) {
                i2 = -1;
                break;
            }
            i2 = l34Var.H.keyAt(i3);
            if (l34Var.H.valueAt(i3) == i) {
                break;
            }
            i3++;
        }
        if (i2 >= 0) {
            float f = m34Var.n;
            if (f >= 0.0f) {
                paddingTop = b34Var.getPaddingTop();
            } else {
                f = m34Var.b();
                m34Var.n = f;
                paddingTop = b34Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - an.M(102.0f);
            int i5 = b34.r3;
            b34Var.I1(i2, M);
        }
        return true;
    }
}
