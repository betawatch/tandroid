// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut8 implements vd, aqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt8 b;

    public /* synthetic */ ut8(vt8 vt8Var, byte b) {
        this.a = b;
        this.b = vt8Var;
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((ykc) obj).d == 1) {
            kxb kxbVar = (kxb) view;
            boolean z = !kxbVar.e.h;
            vt8 vt8Var = this.b;
            vt8Var.n = z;
            kxbVar.setChecked(z);
            vt8Var.d.g3.O(true);
            vt8Var.Z(true);
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        vt8 vt8Var = this.b;
        switch (b) {
            case 0:
                vt8Var.d0();
                break;
            default:
                vt8Var.finishFragment();
                break;
        }
    }
}
