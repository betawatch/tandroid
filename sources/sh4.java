// default package

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class sh4 extends dc5 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final gg9 V;
    public boolean W;
    public boolean X;

    public sh4(int i, gf5 gf5Var) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = gf5Var;
        this.U = 0;
    }

    public boolean A1() {
        return true;
    }

    @Override // sg9
    public final void P() {
        this.Q.clear();
        z1();
    }

    @Override // dc5, sg9
    public final void U(RecyclerView recyclerView, int i, int i2) {
        super.U(recyclerView, i, i2);
        z1();
    }

    @Override // dc5, sg9
    public final void V(RecyclerView recyclerView) {
        this.Q.clear();
        z1();
        super.V(recyclerView);
    }

    @Override // dc5, sg9
    public final void W(RecyclerView recyclerView, int i, int i2) {
        super.W(recyclerView, i, i2);
        z1();
    }

    @Override // dc5, sg9
    public final void X(RecyclerView recyclerView, int i, int i2) {
        super.X(recyclerView, i, i2);
        z1();
    }

    @Override // sg9
    public final void Y() {
        z1();
    }

    @Override // dc5, sg9
    public final void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.Z(recyclerView, i, i2, obj);
        z1();
    }

    @Override // sg9
    public final void c0(yj2 yj2Var, eh9 eh9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(yj2Var, eh9Var, i, i2);
    }

    @Override // qb6, sg9
    public final boolean e() {
        return this.X;
    }

    @Override // dc5
    public final void v1(int i, View view, boolean z) {
        if (this.V.I(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((tg9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        gg9 gg9Var;
        lg9 adapter;
        int i;
        gg9 gg9Var2;
        if (this.S <= 0 || !A1() || (adapter = (gg9Var = this.V).getAdapter()) == null) {
            return;
        }
        int i2 = this.J;
        boolean z = true;
        int b = adapter.b() - 1;
        yp ypVar = this.O;
        boolean z2 = true;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i = this.U;
            if (i3 >= b) {
                gg9Var2 = gg9Var;
                break;
            }
            int i6 = ypVar.i(i3);
            i4 += i6;
            if (i6 == i2 || i4 > i2) {
                z2 = z;
                i4 = i6;
            }
            if (z2) {
                int d = adapter.d(i3);
                SparseArray sparseArray = this.Q;
                hh9 hh9Var = (hh9) sparseArray.get(d, null);
                if (hh9Var == null) {
                    hh9Var = adapter.a(gg9Var, d);
                    View view = hh9Var.a;
                    sparseArray.put(d, hh9Var);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(n());
                    }
                }
                View view2 = hh9Var.a;
                if (this.W) {
                    adapter.t(hh9Var, i3);
                }
                tg9 tg9Var = (tg9) view2.getLayoutParams();
                gg9Var2 = gg9Var;
                view2.measure(sg9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) tg9Var).leftMargin + ((ViewGroup.MarginLayoutParams) tg9Var).rightMargin, ((ViewGroup.MarginLayoutParams) tg9Var).width), sg9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) tg9Var).topMargin + ((ViewGroup.MarginLayoutParams) tg9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) tg9Var).height));
                i5 += view2.getMeasuredHeight();
                if (i5 >= (this.S - i) - gg9Var2.getPaddingBottom()) {
                    break;
                } else {
                    z2 = false;
                }
            } else {
                gg9Var2 = gg9Var;
            }
            i3++;
            gg9Var = gg9Var2;
            z = true;
        }
        this.R = Math.max(0, ((this.S - i5) - i) - gg9Var2.getPaddingBottom());
    }

    public sh4(int i, int i2, gg9 gg9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = gg9Var;
        this.U = i2;
    }
}
