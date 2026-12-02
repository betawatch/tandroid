// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class l52 extends pc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p52 b;

    public /* synthetic */ l52(p52 p52Var, byte b) {
        this.a = b;
        this.b = p52Var;
    }

    @Override // pc9
    public final void a(RecyclerView recyclerView, int i) {
        eb9 eb9Var;
        byte b = this.a;
        p52 p52Var = this.b;
        switch (b) {
            case 0:
                eu euVar = p52Var.g0;
                j22 j22Var = p52Var.d;
                boolean z = i != 0;
                p52Var.c0 = z;
                if (!z && p52Var.a0 != null) {
                    p52Var.a0 = null;
                }
                if (i == 0) {
                    int q0 = j22Var.q0();
                    int i2 = j22Var.s;
                    if (((j22Var.f3.b[0] - i2) - q0) + i2 < j22Var.N0() && (eb9Var = (eb9) euVar.L(0)) != null) {
                        View view = eb9Var.a;
                        if (view.getTop() > 0) {
                            euVar.A0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            default:
                if (i == 1 && p52Var.u0 && p52Var.v0) {
                    j22 j22Var2 = p52Var.d;
                    j22Var2.j(j22Var2.getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                p52 p52Var = this.b;
                p52Var.w0();
                if (p52Var.a0 != null) {
                    p52Var.b0 += i2;
                }
                p52Var.d.q1(p52Var, i2);
                break;
        }
    }
}
