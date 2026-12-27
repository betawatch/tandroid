// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s8e extends dm4 {
    public final /* synthetic */ b9e Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8e(b9e b9eVar, int i, r8e r8eVar) {
        super(5, i, r8eVar);
        this.Y = b9eVar;
    }

    @Override // dm4
    public final boolean A1() {
        b9e b9eVar = this.Y;
        return b9eVar.n.getAdapter() == b9eVar.w;
    }

    @Override // vh6
    public final boolean X0() {
        return oo6.a0;
    }

    @Override // ph5, vh6, bo9
    public final int n0(int i, ul2 ul2Var, no9 no9Var) {
        int i2;
        View m;
        b9e b9eVar = this.Y;
        if (b9eVar.R) {
            return super.n0(i, ul2Var, no9Var);
        }
        int i3 = 0;
        if (b9eVar.P != null) {
            return 0;
        }
        if (b9eVar.Q) {
            while (true) {
                i2 = 1;
                if (i3 >= r()) {
                    break;
                }
                r8e r8eVar = b9eVar.n;
                View q = q(i3);
                r8eVar.getClass();
                int U = RecyclerView.U(q);
                if (U < 1) {
                    i2 = U;
                    break;
                }
                i3++;
            }
            if (i2 == 0 && (m = b9eVar.r.m(i2)) != null && m.getTop() - i > an.M(58.0f)) {
                i = m.getTop() - an.M(58.0f);
            }
        }
        return super.n0(i, ul2Var, no9Var);
    }

    @Override // ph5, vh6, bo9
    public final boolean x0() {
        return false;
    }
}
