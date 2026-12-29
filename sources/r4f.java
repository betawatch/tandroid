// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class r4f extends mi4 {
    public final /* synthetic */ y4f Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4f(y4f y4fVar, int i, qx qxVar) {
        super(5, i, qxVar);
        this.Y = y4fVar;
    }

    @Override // mi4
    public final boolean A1() {
        y4f y4fVar = this.Y;
        return y4fVar.n.getAdapter() == y4fVar.w;
    }

    @Override // xb6
    public final boolean X0() {
        return fj6.a0;
    }

    @Override // pd5, xb6, nh9
    public final int n0(int i, jj2 jj2Var, zh9 zh9Var) {
        int i2;
        View m;
        y4f y4fVar = this.Y;
        if (y4fVar.R) {
            return super.n0(i, jj2Var, zh9Var);
        }
        int i3 = 0;
        if (y4fVar.P != null) {
            return 0;
        }
        if (y4fVar.Q) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                qx qxVar = y4fVar.n;
                View q = q(i3);
                qxVar.getClass();
                int U = RecyclerView.U(q);
                if (U < 1) {
                    i2 = U;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = y4fVar.r.m(i2)) != null && m.getTop() - i > nm.M(58.0f)) {
                i = m.getTop() - nm.M(58.0f);
            }
        }
        return super.n0(i, jj2Var, zh9Var);
    }

    @Override // pd5, xb6, nh9
    public final boolean x0() {
        return false;
    }
}
