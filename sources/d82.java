// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class d82 extends lp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h82 b;

    public /* synthetic */ d82(h82 h82Var, byte b) {
        this.a = b;
        this.b = h82Var;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        eo9 eo9Var;
        byte b = this.a;
        h82 h82Var = this.b;
        switch (b) {
            case 0:
                ew ewVar = h82Var.j0;
                a52 a52Var = h82Var.d;
                boolean z = i != 0;
                h82Var.f0 = z;
                if (!z && h82Var.d0 != null) {
                    h82Var.d0 = null;
                }
                if (i == 0) {
                    int p0 = a52Var.p0();
                    int i2 = a52Var.s;
                    if (((a52Var.i3.b[0] - i2) - p0) + i2 < a52Var.N0() && (eo9Var = (eo9) ewVar.N(0)) != null) {
                        View view = eo9Var.a;
                        if (view.getTop() > 0) {
                            ewVar.C0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            default:
                if (i == 1 && h82Var.x0 && h82Var.y0) {
                    a52 a52Var2 = h82Var.d;
                    a52Var2.j(a52Var2.getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                h82 h82Var = this.b;
                h82Var.x0();
                if (h82Var.d0 != null) {
                    h82Var.e0 += i2;
                }
                h82Var.d.q1(h82Var, i2);
                break;
        }
    }
}
