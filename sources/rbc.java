// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rbc extends kg4 {
    public final /* synthetic */ acc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rbc(acc accVar, int i, qbc qbcVar) {
        super(5, i, qbcVar);
        this.Y = accVar;
    }

    @Override // kg4
    public final boolean A1() {
        acc accVar = this.Y;
        return accVar.n.getAdapter() == accVar.w;
    }

    @Override // u86
    public final boolean X0() {
        return of6.a0;
    }

    @Override // l95, u86, zc9
    public final int n0(int i, dj2 dj2Var, ld9 ld9Var) {
        int i2;
        View m;
        acc accVar = this.Y;
        if (accVar.O) {
            return super.n0(i, dj2Var, ld9Var);
        }
        int i3 = 0;
        if (accVar.M != null) {
            return 0;
        }
        if (accVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                qbc qbcVar = accVar.n;
                View q = q(i3);
                qbcVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = accVar.r.m(i2)) != null && m.getTop() - i > ol.M(58.0f)) {
                i = m.getTop() - ol.M(58.0f);
            }
        }
        return super.n0(i, dj2Var, ld9Var);
    }

    @Override // l95, u86, zc9
    public final boolean x0() {
        return false;
    }
}
