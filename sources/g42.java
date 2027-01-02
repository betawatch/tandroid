// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g42 extends p89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k42 b;

    public /* synthetic */ g42(k42 k42Var, byte b) {
        this.a = b;
        this.b = k42Var;
    }

    @Override // p89
    public final void a(RecyclerView recyclerView, int i) {
        k79 k79Var;
        byte b = this.a;
        k42 k42Var = this.b;
        switch (b) {
            case 0:
                pv pvVar = k42Var.j0;
                f12 f12Var = k42Var.d;
                boolean z = i != 0;
                k42Var.f0 = z;
                if (!z && k42Var.d0 != null) {
                    k42Var.d0 = null;
                }
                if (i == 0) {
                    int q0 = f12Var.q0();
                    int i2 = f12Var.s;
                    if (((f12Var.i3.b[0] - i2) - q0) + i2 < f12Var.N0() && (k79Var = (k79) pvVar.N(0)) != null) {
                        View view = k79Var.a;
                        if (view.getTop() > 0) {
                            pvVar.C0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            default:
                if (i == 1 && k42Var.x0 && k42Var.y0) {
                    f12 f12Var2 = k42Var.d;
                    f12Var2.j(f12Var2.getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                k42 k42Var = this.b;
                k42Var.x0();
                if (k42Var.d0 != null) {
                    k42Var.e0 += i2;
                }
                k42Var.d.q1(k42Var, i2);
                break;
        }
    }
}
