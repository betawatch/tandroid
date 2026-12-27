// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class eae extends em4 {
    public final /* synthetic */ nae Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eae(nae naeVar, int i, dae daeVar) {
        super(5, i, daeVar);
        this.Y = naeVar;
    }

    @Override // em4
    public final boolean A1() {
        nae naeVar = this.Y;
        return naeVar.n.getAdapter() == naeVar.w;
    }

    @Override // xh6
    public final boolean X0() {
        return qo6.a0;
    }

    @Override // rh5, xh6, ap9
    public final int n0(int i, vl2 vl2Var, mp9 mp9Var) {
        int i2;
        View m;
        nae naeVar = this.Y;
        if (naeVar.R) {
            return super.n0(i, vl2Var, mp9Var);
        }
        int i3 = 0;
        if (naeVar.P != null) {
            return 0;
        }
        if (naeVar.Q) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                dae daeVar = naeVar.n;
                View q = q(i3);
                daeVar.getClass();
                int U = RecyclerView.U(q);
                if (U < 1) {
                    i2 = U;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = naeVar.r.m(i2)) != null && m.getTop() - i > an.M(58.0f)) {
                i = m.getTop() - an.M(58.0f);
            }
        }
        return super.n0(i, vl2Var, mp9Var);
    }

    @Override // rh5, xh6, ap9
    public final boolean x0() {
        return false;
    }
}
