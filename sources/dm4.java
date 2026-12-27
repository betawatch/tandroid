// default package

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class dm4 extends ph5 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final pn9 V;
    public boolean W;
    public boolean X;

    public dm4(int i, wk5 wk5Var) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = wk5Var;
        this.U = 0;
    }

    public boolean A1() {
        return true;
    }

    @Override // bo9
    public final void P() {
        this.Q.clear();
        z1();
    }

    @Override // ph5, bo9
    public final void U(RecyclerView recyclerView, int i, int i2) {
        super.U(recyclerView, i, i2);
        z1();
    }

    @Override // ph5, bo9
    public final void V(RecyclerView recyclerView) {
        this.Q.clear();
        z1();
        super.V(recyclerView);
    }

    @Override // ph5, bo9
    public final void W(RecyclerView recyclerView, int i, int i2) {
        super.W(recyclerView, i, i2);
        z1();
    }

    @Override // ph5, bo9
    public final void X(RecyclerView recyclerView, int i, int i2) {
        super.X(recyclerView, i, i2);
        z1();
    }

    @Override // bo9
    public final void Y() {
        z1();
    }

    @Override // ph5, bo9
    public final void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.Z(recyclerView, i, i2, obj);
        z1();
    }

    @Override // bo9
    public final void c0(ul2 ul2Var, no9 no9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(ul2Var, no9Var, i, i2);
    }

    @Override // vh6, bo9
    public final boolean e() {
        return this.X;
    }

    @Override // ph5
    public final void v1(int i, View view, boolean z) {
        if (this.V.J(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((co9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        pn9 pn9Var;
        un9 adapter;
        int i;
        pn9 pn9Var2;
        if (this.S <= 0 || !A1() || (adapter = (pn9Var = this.V).getAdapter()) == null) {
            return;
        }
        int i2 = this.J;
        boolean z = true;
        int b = adapter.b() - 1;
        xq xqVar = this.O;
        boolean z2 = true;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i = this.U;
            if (i3 >= b) {
                pn9Var2 = pn9Var;
                break;
            }
            int i6 = xqVar.i(i3);
            i4 += i6;
            if (i6 == i2 || i4 > i2) {
                z2 = z;
                i4 = i6;
            }
            if (z2) {
                int d = adapter.d(i3);
                SparseArray sparseArray = this.Q;
                qo9 qo9Var = (qo9) sparseArray.get(d, null);
                if (qo9Var == null) {
                    qo9Var = adapter.a(pn9Var, d);
                    View view = qo9Var.a;
                    sparseArray.put(d, qo9Var);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(n());
                    }
                }
                View view2 = qo9Var.a;
                if (this.W) {
                    adapter.t(qo9Var, i3);
                }
                co9 co9Var = (co9) view2.getLayoutParams();
                pn9Var2 = pn9Var;
                view2.measure(bo9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) co9Var).leftMargin + ((ViewGroup.MarginLayoutParams) co9Var).rightMargin, ((ViewGroup.MarginLayoutParams) co9Var).width), bo9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) co9Var).topMargin + ((ViewGroup.MarginLayoutParams) co9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) co9Var).height));
                i5 += view2.getMeasuredHeight();
                if (i5 >= (this.S - i) - pn9Var2.getPaddingBottom()) {
                    break;
                } else {
                    z2 = false;
                }
            } else {
                pn9Var2 = pn9Var;
            }
            i3++;
            pn9Var = pn9Var2;
            z = true;
        }
        this.R = Math.max(0, ((this.S - i5) - i) - pn9Var2.getPaddingBottom());
    }

    public dm4(int i, int i2, pn9 pn9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = pn9Var;
        this.U = i2;
    }
}
