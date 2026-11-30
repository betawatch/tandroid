// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r9c extends ue4 {
    public final /* synthetic */ aac Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9c(aac aacVar, int i, q9c q9cVar) {
        super(5, i, q9cVar);
        this.Y = aacVar;
    }

    @Override // ue4
    public final boolean A1() {
        aac aacVar = this.Y;
        return aacVar.n.getAdapter() == aacVar.w;
    }

    @Override // e76
    public final boolean X0() {
        return xd6.a0;
    }

    @Override // u75, e76, fb9
    public final int n0(int i, xh2 xh2Var, rb9 rb9Var) {
        int i2;
        View m;
        aac aacVar = this.Y;
        if (aacVar.O) {
            return super.n0(i, xh2Var, rb9Var);
        }
        int i3 = 0;
        if (aacVar.M != null) {
            return 0;
        }
        if (aacVar.N) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                q9c q9cVar = aacVar.n;
                View q = q(i3);
                q9cVar.getClass();
                int S = RecyclerView.S(q);
                if (S < 1) {
                    i2 = S;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = aacVar.r.m(i2)) != null && m.getTop() - i > hl.M(58.0f)) {
                i = m.getTop() - hl.M(58.0f);
            }
        }
        return super.n0(i, xh2Var, rb9Var);
    }

    @Override // u75, e76, fb9
    public final boolean x0() {
        return false;
    }
}
