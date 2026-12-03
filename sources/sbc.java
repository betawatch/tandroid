// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class sbc extends lg4 {
    public final /* synthetic */ bcc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sbc(bcc bccVar, int i, rbc rbcVar) {
        super(5, i, rbcVar);
        this.Y = bccVar;
    }

    @Override // lg4
    public final boolean A1() {
        bcc bccVar = this.Y;
        return bccVar.n.getAdapter() == bccVar.w;
    }

    @Override // w86
    public final boolean X0() {
        return qf6.a0;
    }

    @Override // n95, w86, ad9
    public final int n0(int i, ej2 ej2Var, md9 md9Var) {
        int i2;
        View m;
        bcc bccVar = this.Y;
        if (bccVar.O) {
            return super.n0(i, ej2Var, md9Var);
        }
        int i3 = 0;
        if (bccVar.M != null) {
            return 0;
        }
        if (bccVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                rbc rbcVar = bccVar.n;
                View q = q(i3);
                rbcVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = bccVar.r.m(i2)) != null && m.getTop() - i > pl.M(58.0f)) {
                i = m.getTop() - pl.M(58.0f);
            }
        }
        return super.n0(i, ej2Var, md9Var);
    }

    @Override // n95, w86, ad9
    public final boolean x0() {
        return false;
    }
}
