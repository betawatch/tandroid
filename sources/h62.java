// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h62 extends yf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l62 b;

    public /* synthetic */ h62(l62 l62Var, byte b) {
        this.a = b;
        this.b = l62Var;
    }

    @Override // yf9
    public final void a(RecyclerView recyclerView, int i) {
        re9 re9Var;
        byte b = this.a;
        l62 l62Var = this.b;
        switch (b) {
            case 0:
                cv cvVar = l62Var.g0;
                f32 f32Var = l62Var.d;
                boolean z = i != 0;
                l62Var.c0 = z;
                if (!z && l62Var.a0 != null) {
                    l62Var.a0 = null;
                }
                if (i == 0) {
                    int q0 = f32Var.q0();
                    int i2 = f32Var.s;
                    if (((f32Var.f3.b[0] - i2) - q0) + i2 < f32Var.N0() && (re9Var = (re9) cvVar.L(0)) != null) {
                        View view = re9Var.a;
                        if (view.getTop() > 0) {
                            cvVar.A0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            default:
                if (i == 1 && l62Var.u0 && l62Var.v0) {
                    f32 f32Var2 = l62Var.d;
                    f32Var2.j(f32Var2.getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // yf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                l62 l62Var = this.b;
                l62Var.w0();
                if (l62Var.a0 != null) {
                    l62Var.b0 += i2;
                }
                l62Var.d.q1(l62Var, i2);
                break;
        }
    }
}
