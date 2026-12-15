// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bs8 implements vd, vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cs8 b;

    public /* synthetic */ bs8(cs8 cs8Var, byte b) {
        this.a = b;
        this.b = cs8Var;
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((gic) obj).d == 1) {
            avb avbVar = (avb) view;
            boolean z = !avbVar.e.h;
            cs8 cs8Var = this.b;
            cs8Var.n = z;
            avbVar.setChecked(z);
            cs8Var.d.h3.O(true);
            cs8Var.a0(true);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        cs8 cs8Var = this.b;
        switch (b) {
            case 0:
                cs8Var.e0();
                break;
            default:
                cs8Var.finishFragment();
                break;
        }
    }
}
