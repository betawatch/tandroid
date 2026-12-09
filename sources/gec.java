// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gec extends dh4 {
    public final /* synthetic */ pec Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gec(pec pecVar, int i, fec fecVar) {
        super(5, i, fecVar);
        this.Y = pecVar;
    }

    @Override // dh4
    public final boolean A1() {
        pec pecVar = this.Y;
        return pecVar.n.getAdapter() == pecVar.w;
    }

    @Override // ra6
    public final boolean X0() {
        return kh6.a0;
    }

    @Override // gb5, ra6, tf9
    public final int n0(int i, mj2 mj2Var, fg9 fg9Var) {
        int i2;
        View m;
        pec pecVar = this.Y;
        if (pecVar.O) {
            return super.n0(i, mj2Var, fg9Var);
        }
        int i3 = 0;
        if (pecVar.M != null) {
            return 0;
        }
        if (pecVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                fec fecVar = pecVar.n;
                View q = q(i3);
                fecVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = pecVar.r.m(i2)) != null && m.getTop() - i > bm.M(58.0f)) {
                i = m.getTop() - bm.M(58.0f);
            }
        }
        return super.n0(i, mj2Var, fg9Var);
    }

    @Override // gb5, ra6, tf9
    public final boolean x0() {
        return false;
    }
}
