// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class arc extends lm4 {
    public final /* synthetic */ jrc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public arc(jrc jrcVar, int i, zqc zqcVar) {
        super(5, i, zqcVar);
        this.Y = jrcVar;
    }

    @Override // lm4
    public final boolean A1() {
        jrc jrcVar = this.Y;
        return jrcVar.n.getAdapter() == jrcVar.w;
    }

    @Override // di6
    public final boolean X0() {
        return xo6.a0;
    }

    @Override // ai5, di6, gp9
    public final int n0(int i, em2 em2Var, sp9 sp9Var) {
        int i2;
        View m;
        jrc jrcVar = this.Y;
        if (jrcVar.R) {
            return super.n0(i, em2Var, sp9Var);
        }
        int i3 = 0;
        if (jrcVar.P != null) {
            return 0;
        }
        if (jrcVar.Q) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                zqc zqcVar = jrcVar.n;
                View q = q(i3);
                zqcVar.getClass();
                int U = RecyclerView.U(q);
                if (U < 1) {
                    i2 = U;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = jrcVar.r.m(i2)) != null && m.getTop() - i > cn.M(58.0f)) {
                i = m.getTop() - cn.M(58.0f);
            }
        }
        return super.n0(i, em2Var, sp9Var);
    }

    @Override // ai5, di6, gp9
    public final boolean x0() {
        return false;
    }
}
