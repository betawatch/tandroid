// default package

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class ph4 extends yb5 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final ag9 V;
    public boolean W;
    public boolean X;

    public ph4(int i, bf5 bf5Var) {
        super(i, false);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = bf5Var;
        this.U = 0;
    }

    public boolean A1() {
        return true;
    }

    @Override // mg9
    public final void P() {
        this.Q.clear();
        z1();
    }

    @Override // yb5, mg9
    public final void U(RecyclerView recyclerView, int i, int i2) {
        super.U(recyclerView, i, i2);
        z1();
    }

    @Override // yb5, mg9
    public final void V(RecyclerView recyclerView) {
        this.Q.clear();
        z1();
        super.V(recyclerView);
    }

    @Override // yb5, mg9
    public final void W(RecyclerView recyclerView, int i, int i2) {
        super.W(recyclerView, i, i2);
        z1();
    }

    @Override // yb5, mg9
    public final void X(RecyclerView recyclerView, int i, int i2) {
        super.X(recyclerView, i, i2);
        z1();
    }

    @Override // mg9
    public final void Y() {
        z1();
    }

    @Override // yb5, mg9
    public final void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.Z(recyclerView, i, i2, obj);
        z1();
    }

    @Override // mg9
    public final void c0(yj2 yj2Var, yg9 yg9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(yj2Var, yg9Var, i, i2);
    }

    @Override // lb6, mg9
    public final boolean e() {
        return this.X;
    }

    @Override // yb5
    public final void v1(int i, View view, boolean z) {
        if (this.V.I(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((ng9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        ag9 ag9Var;
        fg9 adapter;
        int i;
        ag9 ag9Var2;
        if (this.S <= 0 || !A1() || (adapter = (ag9Var = this.V).getAdapter()) == null) {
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
                ag9Var2 = ag9Var;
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
                bh9 bh9Var = (bh9) sparseArray.get(d, null);
                if (bh9Var == null) {
                    bh9Var = adapter.a(ag9Var, d);
                    View view = bh9Var.a;
                    sparseArray.put(d, bh9Var);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(n());
                    }
                }
                View view2 = bh9Var.a;
                if (this.W) {
                    adapter.t(bh9Var, i3);
                }
                ng9 ng9Var = (ng9) view2.getLayoutParams();
                ag9Var2 = ag9Var;
                view2.measure(mg9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) ng9Var).leftMargin + ((ViewGroup.MarginLayoutParams) ng9Var).rightMargin, ((ViewGroup.MarginLayoutParams) ng9Var).width), mg9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) ng9Var).topMargin + ((ViewGroup.MarginLayoutParams) ng9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) ng9Var).height));
                i5 += view2.getMeasuredHeight();
                if (i5 >= (this.S - i) - ag9Var2.getPaddingBottom()) {
                    break;
                } else {
                    z2 = false;
                }
            } else {
                ag9Var2 = ag9Var;
            }
            i3++;
            ag9Var = ag9Var2;
            z = true;
        }
        this.R = Math.max(0, ((this.S - i5) - i) - ag9Var2.getPaddingBottom());
    }

    public ph4(int i, int i2, ag9 ag9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = ag9Var;
        this.U = i2;
    }
}
