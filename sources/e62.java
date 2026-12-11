// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class e62 extends pf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i62 b;

    public /* synthetic */ e62(i62 i62Var, byte b) {
        this.a = b;
        this.b = i62Var;
    }

    @Override // pf9
    public final void a(RecyclerView recyclerView, int i) {
        ie9 ie9Var;
        byte b = this.a;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
                bv bvVar = i62Var.g0;
                b32 b32Var = i62Var.d;
                boolean z = i != 0;
                i62Var.c0 = z;
                if (!z && i62Var.a0 != null) {
                    i62Var.a0 = null;
                }
                if (i == 0) {
                    int q0 = b32Var.q0();
                    int i2 = b32Var.s;
                    if (((b32Var.f3.b[0] - i2) - q0) + i2 < b32Var.N0() && (ie9Var = (ie9) bvVar.L(0)) != null) {
                        View view = ie9Var.a;
                        if (view.getTop() > 0) {
                            bvVar.A0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            default:
                if (i == 1 && i62Var.u0 && i62Var.v0) {
                    b32 b32Var2 = i62Var.d;
                    b32Var2.j(b32Var2.getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                i62 i62Var = this.b;
                i62Var.w0();
                if (i62Var.a0 != null) {
                    i62Var.b0 += i2;
                }
                i62Var.d.q1(i62Var, i2);
                break;
        }
    }
}
