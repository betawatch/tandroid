// default package

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class qe4 extends h66 {
    public final SparseArray I;
    public int J;
    public int K;
    public int L;
    public int M;
    public final a89 N;
    public boolean O;
    public boolean P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final boolean T;

    public qe4(int i, int i2, a89 a89Var) {
        super(1, false);
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = a89Var;
        this.M = i;
    }

    @Override // k89
    public final void O(View view) {
        if (this.T) {
            a89 a89Var = this.N;
            View I = a89Var.I(view);
            if ((I == null ? null : a89Var.W(I)).b() == A() - 1) {
                ((ViewGroup.MarginLayoutParams) ((l89) view.getLayoutParams())).height = Math.max(this.J, 0);
            }
        }
        super.O(view);
    }

    @Override // k89
    public final void P() {
        this.I.clear();
        o1();
    }

    @Override // k89
    public final void U(RecyclerView recyclerView, int i, int i2) {
        o1();
    }

    @Override // k89
    public final void V(RecyclerView recyclerView) {
        this.I.clear();
        o1();
    }

    @Override // k89
    public final void W(RecyclerView recyclerView, int i, int i2) {
        o1();
    }

    @Override // k89
    public final void X(RecyclerView recyclerView, int i, int i2) {
        o1();
    }

    @Override // k89
    public final void Y() {
        o1();
    }

    @Override // k89
    public final void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        o1();
        o1();
    }

    @Override // k89
    public final void c0(bh2 bh2Var, w89 w89Var, int i, int i2) {
        int i3 = this.K;
        this.L = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.K = size;
        if (i3 != size) {
            o1();
        }
        super.c0(bh2Var, w89Var, i, i2);
    }

    @Override // h66, k89
    public final boolean e() {
        return this.Q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o1() {
        a89 a89Var;
        d89 adapter;
        if (this.K <= 0 || (adapter = (a89Var = this.N).getAdapter()) == null) {
            return;
        }
        int b = adapter.b() - 1;
        int i = 0;
        int i2 = 0;
        for (int i3 = this.O; i3 < b; i3++) {
            int d = adapter.d(i3);
            SparseArray sparseArray = this.I;
            z89 z89Var = (z89) sparseArray.get(d, null);
            if (z89Var == null) {
                z89Var = adapter.a(a89Var, d);
                View view = z89Var.a;
                sparseArray.put(d, z89Var);
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(n());
                }
            }
            View view2 = z89Var.a;
            if (this.P) {
                adapter.t(z89Var, i3);
            }
            l89 l89Var = (l89) view2.getLayoutParams();
            view2.measure(k89.s(d(), this.L, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) l89Var).leftMargin + ((ViewGroup.MarginLayoutParams) l89Var).rightMargin, ((ViewGroup.MarginLayoutParams) l89Var).width), k89.s(this.Q, this.K, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) l89Var).topMargin + ((ViewGroup.MarginLayoutParams) l89Var).bottomMargin, ((ViewGroup.MarginLayoutParams) l89Var).height));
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
            this.J = Math.max(i5, ((i6 - this.M) - a89Var.getPaddingBottom()) + i2);
        } else {
            this.J = Math.max(i5, (i6 - this.M) - a89Var.getPaddingBottom());
        }
    }

    public qe4(int i, a89 a89Var) {
        this.I = new SparseArray();
        this.J = -1;
        this.P = true;
        this.Q = true;
        this.T = true;
        this.N = a89Var;
        this.M = i;
    }
}
