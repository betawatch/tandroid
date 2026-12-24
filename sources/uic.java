// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class uic extends ph4 {
    public final /* synthetic */ djc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uic(djc djcVar, int i, tic ticVar) {
        super(5, i, ticVar);
        this.Y = djcVar;
    }

    @Override // ph4
    public final boolean A1() {
        djc djcVar = this.Y;
        return djcVar.n.getAdapter() == djcVar.w;
    }

    @Override // cc6
    public final boolean X0() {
        return wi6.a0;
    }

    @Override // jc5, cc6, ni9
    public final int n0(int i, yj2 yj2Var, zi9 zi9Var) {
        int i2;
        View m;
        djc djcVar = this.Y;
        if (djcVar.O) {
            return super.n0(i, yj2Var, zi9Var);
        }
        int i3 = 0;
        if (djcVar.M != null) {
            return 0;
        }
        if (djcVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                tic ticVar = djcVar.n;
                View q = q(i3);
                ticVar.getClass();
                int U = RecyclerView.U(q);
                if (U < 1) {
                    i2 = U;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = djcVar.r.m(i2)) != null && m.getTop() - i > bm.M(58.0f)) {
                i = m.getTop() - bm.M(58.0f);
            }
        }
        return super.n0(i, yj2Var, zi9Var);
    }

    @Override // jc5, cc6, ni9
    public final boolean x0() {
        return false;
    }
}
