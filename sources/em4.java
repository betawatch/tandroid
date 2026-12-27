// default package

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class em4 extends vh6 {
    public final SparseArray I;
    public int J;
    public int K;
    public int L;
    public int M;
    public final pn9 N;
    public boolean O;
    public boolean P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final boolean T;

    public em4(int i, int i2, pn9 pn9Var) {
        super(1, false);
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = pn9Var;
        this.M = i;
    }

    @Override // bo9
    public final void O(View view) {
        if (this.T) {
            pn9 pn9Var = this.N;
            View I = pn9Var.I(view);
            if ((I == null ? null : pn9Var.W(I)).b() == A() - 1) {
                ((ViewGroup.MarginLayoutParams) ((co9) view.getLayoutParams())).height = Math.max(this.J, 0);
            }
        }
        super.O(view);
    }

    @Override // bo9
    public final void P() {
        this.I.clear();
        o1();
    }

    @Override // bo9
    public final void U(RecyclerView recyclerView, int i, int i2) {
        o1();
    }

    @Override // bo9
    public final void V(RecyclerView recyclerView) {
        this.I.clear();
        o1();
    }

    @Override // bo9
    public final void W(RecyclerView recyclerView, int i, int i2) {
        o1();
    }

    @Override // bo9
    public final void X(RecyclerView recyclerView, int i, int i2) {
        o1();
    }

    @Override // bo9
    public final void Y() {
        o1();
    }

    @Override // bo9
    public final void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        o1();
        o1();
    }

    @Override // bo9
    public final void c0(ul2 ul2Var, no9 no9Var, int i, int i2) {
        int i3 = this.K;
        this.L = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.K = size;
        if (i3 != size) {
            o1();
        }
        super.c0(ul2Var, no9Var, i, i2);
    }

    @Override // vh6, bo9
    public final boolean e() {
        return this.Q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o1() {
        pn9 pn9Var;
        un9 adapter;
        if (this.K <= 0 || (adapter = (pn9Var = this.N).getAdapter()) == null) {
            return;
        }
        int b = adapter.b() - 1;
        int i = 0;
        int i2 = 0;
        for (int i3 = this.O; i3 < b; i3++) {
            int d = adapter.d(i3);
            SparseArray sparseArray = this.I;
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
            if (this.P) {
                adapter.t(qo9Var, i3);
            }
            co9 co9Var = (co9) view2.getLayoutParams();
            view2.measure(bo9.s(d(), this.L, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) co9Var).leftMargin + ((ViewGroup.MarginLayoutParams) co9Var).rightMargin, ((ViewGroup.MarginLayoutParams) co9Var).width), bo9.s(this.Q, this.K, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) co9Var).topMargin + ((ViewGroup.MarginLayoutParams) co9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) co9Var).height));
            i += view2.getMeasuredHeight();
            if (i3 == 0) {
                i2 = view2.getMeasuredHeight();
            }
            boolean z = this.R;
            int i4 = this.K;
            if (!z) {
                if (i >= i4) {
                    break;
                }
            } else {
                if (i >= i4 + i2) {
                    break;
                }
            }
        }
        boolean z2 = this.R;
        int i5 = this.S;
        int i6 = this.K - i;
        if (z2) {
            this.J = Math.max(i5, ((i6 - this.M) - pn9Var.getPaddingBottom()) + i2);
        } else {
            this.J = Math.max(i5, (i6 - this.M) - pn9Var.getPaddingBottom());
        }
    }

    public em4(int i, pn9 pn9Var) {
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = pn9Var;
        this.M = i;
    }
}
