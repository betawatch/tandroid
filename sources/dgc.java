// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dgc extends sh4 {
    public final /* synthetic */ mgc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgc(mgc mgcVar, int i, cgc cgcVar) {
        super(5, i, cgcVar);
        this.Y = mgcVar;
    }

    @Override // sh4
    public final boolean A1() {
        mgc mgcVar = this.Y;
        return mgcVar.n.getAdapter() == mgcVar.w;
    }

    @Override // ob6
    public final boolean X0() {
        return ii6.a0;
    }

    @Override // bc5, ob6, qg9
    public final int n0(int i, yj2 yj2Var, ch9 ch9Var) {
        int i2;
        View m;
        mgc mgcVar = this.Y;
        if (mgcVar.O) {
            return super.n0(i, yj2Var, ch9Var);
        }
        int i3 = 0;
        if (mgcVar.M != null) {
            return 0;
        }
        if (mgcVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                cgc cgcVar = mgcVar.n;
                View q = q(i3);
                cgcVar.getClass();
                int T = RecyclerView.T(q);
                if (T < 1) {
                    i2 = T;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = mgcVar.r.m(i2)) != null && m.getTop() - i > bm.M(58.0f)) {
                i = m.getTop() - bm.M(58.0f);
            }
        }
        return super.n0(i, yj2Var, ch9Var);
    }

    @Override // bc5, ob6, qg9
    public final boolean x0() {
        return false;
    }
}
