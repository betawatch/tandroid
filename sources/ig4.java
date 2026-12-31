// default package

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class ig4 extends va5 {
    public final SparseArray Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final rb9 V;
    public boolean W;
    public boolean X;

    public ig4(int i, mx mxVar) {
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

    @Override // cc9
    public final void P() {
        this.Q.clear();
        z1();
    }

    @Override // va5, cc9
    public final void U(RecyclerView recyclerView, int i, int i2) {
        super.U(recyclerView, i, i2);
        z1();
    }

    @Override // va5, cc9
    public final void V(RecyclerView recyclerView) {
        this.Q.clear();
        z1();
        super.V(recyclerView);
    }

    @Override // va5, cc9
    public final void W(RecyclerView recyclerView, int i, int i2) {
        super.W(recyclerView, i, i2);
        z1();
    }

    @Override // va5, cc9
    public final void X(RecyclerView recyclerView, int i, int i2) {
        super.X(recyclerView, i, i2);
        z1();
    }

    @Override // cc9
    public final void Y() {
        z1();
    }

    @Override // va5, cc9
    public final void Z(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.Z(recyclerView, i, i2, obj);
        z1();
    }

    @Override // cc9
    public final void c0(xh2 xh2Var, oc9 oc9Var, int i, int i2) {
        int i3 = this.S;
        this.T = View.MeasureSpec.getSize(i);
        int size = View.MeasureSpec.getSize(i2);
        this.S = size;
        if (i3 != size) {
            z1();
        }
        super.c0(xh2Var, oc9Var, i, i2);
    }

    @Override // l86, cc9
    public final boolean e() {
        return this.X;
    }

    @Override // va5
    public final void v1(int i, View view, boolean z) {
        if (this.V.J(view).b() == A() - 1) {
            ((ViewGroup.MarginLayoutParams) ((dc9) view.getLayoutParams())).height = Math.max(this.R, 0);
        }
        super.v1(i, view, z);
    }

    public final void z1() {
        rb9 rb9Var;
        vb9 adapter;
        int i;
        rb9 rb9Var2;
        if (this.S <= 0 || !A1() || (adapter = (rb9Var = this.V).getAdapter()) == null) {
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
                rb9Var2 = rb9Var;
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
                rc9 rc9Var = (rc9) sparseArray.get(d, null);
                if (rc9Var == null) {
                    rc9Var = adapter.a(rb9Var, d);
                    View view = rc9Var.a;
                    sparseArray.put(d, rc9Var);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(n());
                    }
                }
                View view2 = rc9Var.a;
                if (this.W) {
                    adapter.t(rc9Var, i3);
                }
                dc9 dc9Var = (dc9) view2.getLayoutParams();
                rb9Var2 = rb9Var;
                view2.measure(cc9.s(d(), this.T, this.k, D() + C() + ((ViewGroup.MarginLayoutParams) dc9Var).leftMargin + ((ViewGroup.MarginLayoutParams) dc9Var).rightMargin, ((ViewGroup.MarginLayoutParams) dc9Var).width), cc9.s(this.X, this.S, this.l, B() + E() + ((ViewGroup.MarginLayoutParams) dc9Var).topMargin + ((ViewGroup.MarginLayoutParams) dc9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) dc9Var).height));
                i5 += view2.getMeasuredHeight();
                if (i5 >= (this.S - i) - rb9Var2.getPaddingBottom()) {
                    break;
                } else {
                    z2 = false;
                }
            } else {
                rb9Var2 = rb9Var;
            }
            i3++;
            rb9Var = rb9Var2;
            z = true;
        }
        this.R = Math.max(0, ((this.S - i5) - i) - rb9Var2.getPaddingBottom());
    }

    public ig4(int i, int i2, rb9 rb9Var) {
        super(i);
        this.Q = new SparseArray();
        this.R = -1;
        this.W = true;
        this.X = true;
        this.V = rb9Var;
        this.U = i2;
    }
}
