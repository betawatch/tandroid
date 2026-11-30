// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class u42 extends da9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x42 b;

    public /* synthetic */ u42(x42 x42Var, byte b) {
        this.a = b;
        this.b = x42Var;
    }

    @Override // da9
    public final void a(RecyclerView recyclerView, int i) {
        v89 v89Var;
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
                    int M = gl.M(13.0f);
                    s12 s12Var = x42Var.b;
                    int i2 = s12Var.t0;
                    if (((s12Var.Y3[0] - i2) - M) + i2 < a.getCurrentActionBarHeight() && (v89Var = (v89) fuVar.L(0)) != null) {
                        View view = v89Var.a;
                        if (view.getTop() > 0) {
                            fuVar.z0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            default:
                if (i == 1 && x42Var.d0 && x42Var.e0) {
                    gl.u1(x42Var.b.getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                x42 x42Var = this.b;
                x42Var.g0();
                if (x42Var.G != null) {
                    x42Var.H += i2;
                }
                x42Var.b.I1(x42Var, i2);
                break;
        }
    }
}
