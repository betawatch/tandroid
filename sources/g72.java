// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g72 extends sn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k72 b;

    public /* synthetic */ g72(k72 k72Var, byte b) {
        this.a = b;
        this.b = k72Var;
    }

    @Override // sn9
    public final void a(RecyclerView recyclerView, int i) {
        lm9 lm9Var;
        byte b = this.a;
        k72 k72Var = this.b;
        switch (b) {
            case 0:
                ev evVar = k72Var.j0;
                d42 d42Var = k72Var.d;
                boolean z = i != 0;
                k72Var.f0 = z;
                if (!z && k72Var.d0 != null) {
                    k72Var.d0 = null;
                }
                if (i == 0) {
                    int p0 = d42Var.p0();
                    int i2 = d42Var.s;
                    if (((d42Var.i3.b[0] - i2) - p0) + i2 < d42Var.N0() && (lm9Var = (lm9) evVar.N(0)) != null) {
                        View view = lm9Var.a;
                        if (view.getTop() > 0) {
                            evVar.C0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            default:
                if (i == 1 && k72Var.x0 && k72Var.y0) {
                    d42 d42Var2 = k72Var.d;
                    d42Var2.j(d42Var2.getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                k72 k72Var = this.b;
                k72Var.w0();
                if (k72Var.d0 != null) {
                    k72Var.e0 += i2;
                }
                k72Var.d.q1(k72Var, i2);
                break;
        }
    }
}
