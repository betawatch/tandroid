// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d62 extends ue9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h62 b;

    public /* synthetic */ d62(h62 h62Var, byte b) {
        this.a = b;
        this.b = h62Var;
    }

    @Override // ue9
    public final void a(RecyclerView recyclerView, int i) {
        md9 md9Var;
        byte b = this.a;
        h62 h62Var = this.b;
        switch (b) {
            case 0:
                xu xuVar = h62Var.g0;
                b32 b32Var = h62Var.d;
                boolean z = i != 0;
                h62Var.c0 = z;
                if (!z && h62Var.a0 != null) {
                    h62Var.a0 = null;
                }
                if (i == 0) {
                    int q0 = b32Var.q0();
                    int i2 = b32Var.s;
                    if (((b32Var.f3.b[0] - i2) - q0) + i2 < b32Var.N0() && (md9Var = (md9) xuVar.L(0)) != null) {
                        View view = md9Var.a;
                        if (view.getTop() > 0) {
                            xuVar.A0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            default:
                if (i == 1 && h62Var.u0 && h62Var.v0) {
                    b32 b32Var2 = h62Var.d;
                    b32Var2.j(b32Var2.getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                h62 h62Var = this.b;
                h62Var.w0();
                if (h62Var.a0 != null) {
                    h62Var.b0 += i2;
                }
                h62Var.d.q1(h62Var, i2);
                break;
        }
    }
}
