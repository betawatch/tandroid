// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hdc extends vg4 {
    public final /* synthetic */ qdc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hdc(qdc qdcVar, int i, gdc gdcVar) {
        super(5, i, gdcVar);
        this.Y = qdcVar;
    }

    @Override // vg4
    public final boolean A1() {
        qdc qdcVar = this.Y;
        return qdcVar.n.getAdapter() == qdcVar.w;
    }

    @Override // g96
    public final boolean X0() {
        return ag6.a0;
    }

    @Override // v95, g96, fe9
    public final int n0(int i, dj2 dj2Var, re9 re9Var) {
        int i2;
        View m;
        qdc qdcVar = this.Y;
        if (qdcVar.O) {
            return super.n0(i, dj2Var, re9Var);
        }
        int i3 = 0;
        if (qdcVar.M != null) {
            return 0;
        }
        if (qdcVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                gdc gdcVar = qdcVar.n;
                View q = q(i3);
                gdcVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = qdcVar.r.m(i2)) != null && m.getTop() - i > pl.M(58.0f)) {
                i = m.getTop() - pl.M(58.0f);
            }
        }
        return super.n0(i, dj2Var, re9Var);
    }

    @Override // v95, g96, fe9
    public final boolean x0() {
        return false;
    }
}
