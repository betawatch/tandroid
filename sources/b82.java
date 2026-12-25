// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b82 extends lo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f82 b;

    public /* synthetic */ b82(f82 f82Var, byte b) {
        this.a = b;
        this.b = f82Var;
    }

    @Override // lo9
    public final void a(RecyclerView recyclerView, int i) {
        en9 en9Var;
        byte b = this.a;
        f82 f82Var = this.b;
        switch (b) {
            case 0:
                ew ewVar = f82Var.j0;
                y42 y42Var = f82Var.d;
                boolean z = i != 0;
                f82Var.f0 = z;
                if (!z && f82Var.d0 != null) {
                    f82Var.d0 = null;
                }
                if (i == 0) {
                    int p0 = y42Var.p0();
                    int i2 = y42Var.s;
                    if (((y42Var.i3.b[0] - i2) - p0) + i2 < y42Var.N0() && (en9Var = (en9) ewVar.N(0)) != null) {
                        View view = en9Var.a;
                        if (view.getTop() > 0) {
                            ewVar.C0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            default:
                if (i == 1 && f82Var.x0 && f82Var.y0) {
                    y42 y42Var2 = f82Var.d;
                    y42Var2.j(y42Var2.getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                f82 f82Var = this.b;
                f82Var.x0();
                if (f82Var.d0 != null) {
                    f82Var.e0 += i2;
                }
                f82Var.d.q1(f82Var, i2);
                break;
        }
    }
}
