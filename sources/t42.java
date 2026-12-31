// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t42 extends hc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x42 b;

    public /* synthetic */ t42(x42 x42Var, byte b) {
        this.a = b;
        this.b = x42Var;
    }

    @Override // hc9
    public final void a(RecyclerView recyclerView, int i) {
        bb9 bb9Var;
        byte b = this.a;
        x42 x42Var = this.b;
        switch (b) {
            case 0:
                pv pvVar = x42Var.j0;
                s12 s12Var = x42Var.d;
                boolean z = i != 0;
                x42Var.f0 = z;
                if (!z && x42Var.d0 != null) {
                    x42Var.d0 = null;
                }
                if (i == 0) {
                    int p0 = s12Var.p0();
                    int i2 = s12Var.s;
                    if (((s12Var.i3.b[0] - i2) - p0) + i2 < s12Var.N0() && (bb9Var = (bb9) pvVar.N(0)) != null) {
                        View view = bb9Var.a;
                        if (view.getTop() > 0) {
                            pvVar.C0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            default:
                if (i == 1 && x42Var.x0 && x42Var.y0) {
                    s12 s12Var2 = x42Var.d;
                    s12Var2.j(s12Var2.getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // hc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                x42 x42Var = this.b;
                x42Var.w0();
                if (x42Var.d0 != null) {
                    x42Var.e0 += i2;
                }
                x42Var.d.q1(x42Var, i2);
                break;
        }
    }
}
