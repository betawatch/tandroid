// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i09 implements we, iyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j09 b;

    public /* synthetic */ i09(j09 j09Var, byte b) {
        this.a = b;
        this.b = j09Var;
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((htc) obj).d == 1) {
            g5c g5cVar = (g5c) view;
            boolean z = !g5cVar.e.h;
            j09 j09Var = this.b;
            j09Var.n = z;
            g5cVar.setChecked(z);
            j09Var.d.j3.O(true);
            j09Var.g0(true);
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        j09 j09Var = this.b;
        switch (b) {
            case 0:
                j09Var.k0();
                break;
            default:
                j09Var.finishFragment();
                break;
        }
    }
}
