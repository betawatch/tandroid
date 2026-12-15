// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bgc extends rh4 {
    public final /* synthetic */ kgc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgc(kgc kgcVar, int i, agc agcVar) {
        super(5, i, agcVar);
        this.Y = kgcVar;
    }

    @Override // rh4
    public final boolean A1() {
        kgc kgcVar = this.Y;
        return kgcVar.n.getAdapter() == kgcVar.w;
    }

    @Override // nb6
    public final boolean X0() {
        return hi6.a0;
    }

    @Override // ac5, nb6, pg9
    public final int n0(int i, yj2 yj2Var, bh9 bh9Var) {
        int i2;
        View m;
        kgc kgcVar = this.Y;
        if (kgcVar.O) {
            return super.n0(i, yj2Var, bh9Var);
        }
        int i3 = 0;
        if (kgcVar.M != null) {
            return 0;
        }
        if (kgcVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                agc agcVar = kgcVar.n;
                View q = q(i3);
                agcVar.getClass();
                int T = RecyclerView.T(q);
                if (T < 1) {
                    i2 = T;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = kgcVar.r.m(i2)) != null && m.getTop() - i > bm.M(58.0f)) {
                i = m.getTop() - bm.M(58.0f);
            }
        }
        return super.n0(i, yj2Var, bh9Var);
    }

    @Override // ac5, nb6, pg9
    public final boolean x0() {
        return false;
    }
}
