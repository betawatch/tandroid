// default package

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class pe4 extends z85 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final a89 V;
    public boolean W;
    public boolean X;

    public pe4(int i, mx mxVar) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = mxVar;
        this.U = 0;
    }

    public boolean A1() {
        return true;
    }

    @Override // k89
    public final void P() {
        this.Q.clear();
        z1();
    }

    @Override // z85, k89
    public final void U(RecyclerView recyclerView, int i, int i2) {
        super.U(recyclerView, i, i2);
        z1();
    }

    @Override // z85, k89
    public final void V(RecyclerView recyclerView) {
        this.Q.clear();
        z1();
        super.V(recyclerView);
    }

    @Override // z85, k89
    public final void W(RecyclerView recyclerView, int i, int i2) {
        super.W(recyclerView, i, i2);
        z1();
    }

    @Override // z85, k89
    public final void X(RecyclerView recyclerView, int i, int i2) {
        super.X(recyclerView, i, i2);
        z1();
    }

    @Override // k89
    public final void Y() {
        z1();
    }

    @Override // z85, k89
    public final void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.Z(recyclerView, i, i2, obj);
        z1();
    }

    @Override // k89
    public final void c0(bh2 bh2Var, w89 w89Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(bh2Var, w89Var, i, i2);
    }

    @Override // h66, k89
    public final boolean e() {
        return this.X;
    }

    @Override // z85
    public final void v1(int i, View view, boolean z) {
        if (this.V.J(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((l89) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        a89 a89Var;
        d89 adapter;
        int i;
        a89 a89Var2;
        if (this.S <= 0 || !A1() || (adapter = (a89Var = this.V).getAdapter()) == null) {
            return;
        }
        int i2 = this.J;
        boolean z = true;
        int b = adapter.b() - 1;
        mq mqVar = this.O;
        boolean z2 = true;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i = this.U;
            if (i3 >= b) {
                a89Var2 = a89Var;
                break;
            }
            int i6 = mqVar.i(i3);
            i4 += i6;
            if (i6 == i2 || i4 > i2) {
                z2 = z;
                i4 = i6;
            }
            if (z2) {
                int d = adapter.d(i3);
                SparseArray sparseArray = this.Q;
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
                if (this.W) {
                    adapter.t(z89Var, i3);
                }
                l89 l89Var = (l89) view2.getLayoutParams();
                a89Var2 = a89Var;
                view2.measure(k89.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) l89Var).leftMargin + ((ViewGroup.MarginLayoutParams) l89Var).rightMargin, ((ViewGroup.MarginLayoutParams) l89Var).width), k89.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) l89Var).topMargin + ((ViewGroup.MarginLayoutParams) l89Var).bottomMargin, ((ViewGroup.MarginLayoutParams) l89Var).height));
                i5 += view2.getMeasuredHeight();
                if (i5 >= (this.S - i) - a89Var2.getPaddingBottom()) {
                    break;
                } else {
                    z2 = false;
                }
            } else {
                a89Var2 = a89Var;
            }
            i3++;
            a89Var = a89Var2;
            z = true;
        }
        this.R = Math.max(0, ((this.S - i5) - i) - a89Var2.getPaddingBottom());
    }

    public pe4(int i, int i2, a89 a89Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = a89Var;
        this.U = i2;
    }
}
