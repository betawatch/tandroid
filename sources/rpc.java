// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rpc extends jm4 {
    public final /* synthetic */ aqc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rpc(aqc aqcVar, int i, qpc qpcVar) {
        super(5, i, qpcVar);
        this.Y = aqcVar;
    }

    @Override // jm4
    public final boolean A1() {
        aqc aqcVar = this.Y;
        return aqcVar.n.getAdapter() == aqcVar.w;
    }

    @Override // bi6
    public final boolean X0() {
        return uo6.a0;
    }

    @Override // wh5, bi6, go9
    public final int n0(int i, cm2 cm2Var, so9 so9Var) {
        int i2;
        View m;
        aqc aqcVar = this.Y;
        if (aqcVar.R) {
            return super.n0(i, cm2Var, so9Var);
        }
        int i3 = 0;
        if (aqcVar.P != null) {
            return 0;
        }
        if (aqcVar.Q) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                qpc qpcVar = aqcVar.n;
                View q = q(i3);
                qpcVar.getClass();
                int U = RecyclerView.U(q);
                if (U < 1) {
                    i2 = U;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = aqcVar.r.m(i2)) != null && m.getTop() - i > cn.M(58.0f)) {
                i = m.getTop() - cn.M(58.0f);
            }
        }
        return super.n0(i, cm2Var, so9Var);
    }

    @Override // wh5, bi6, go9
    public final boolean x0() {
        return false;
    }
}
