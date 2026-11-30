// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u42 extends kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x42 b;

    public /* synthetic */ u42(x42 x42Var, byte b) {
        this.a = b;
        this.b = x42Var;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        ba9 ba9Var;
        byte b = this.a;
        x42 x42Var = this.b;
        switch (b) {
            case 0:
                fu fuVar = x42Var.M;
                boolean z = i != 0;
                x42Var.I = z;
                if (!z && x42Var.G != null) {
                    x42Var.G = null;
                }
                if (i == 0) {
                    int M = hl.M(13.0f);
                    s12 s12Var = x42Var.b;
                    int i2 = s12Var.t0;
                    if (((s12Var.Y3[0] - i2) - M) + i2 < a.getCurrentActionBarHeight() && (ba9Var = (ba9) fuVar.L(0)) != null) {
                        View view = ba9Var.a;
                        if (view.getTop() > 0) {
                            fuVar.z0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            default:
                if (i == 1 && x42Var.d0 && x42Var.e0) {
                    hl.u1(x42Var.b.getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                x42 x42Var = this.b;
                x42Var.h0();
                if (x42Var.G != null) {
                    x42Var.H += i2;
                }
                x42Var.b.I1(x42Var, i2);
                break;
        }
    }
}
