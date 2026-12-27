// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f09 implements ve, ohe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g09 b;

    public /* synthetic */ f09(g09 g09Var, byte b) {
        this.a = b;
        this.b = g09Var;
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((lce) obj).d == 1) {
            lod lodVar = (lod) view;
            boolean z = !lodVar.e.h;
            g09 g09Var = this.b;
            g09Var.n = z;
            lodVar.setChecked(z);
            g09Var.d.j3.O(true);
            g09Var.h0(true);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        g09 g09Var = this.b;
        switch (b) {
            case 0:
                g09Var.l0();
                break;
            default:
                g09Var.finishFragment();
                break;
        }
    }
}
