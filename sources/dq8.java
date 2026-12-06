// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq8 implements td, kkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq8 b;

    public /* synthetic */ dq8(eq8 eq8Var, byte b) {
        this.a = b;
        this.b = eq8Var;
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((yfc) obj).d == 1) {
            osb osbVar = (osb) view;
            boolean z = !osbVar.e.h;
            eq8 eq8Var = this.b;
            eq8Var.n = z;
            osbVar.setChecked(z);
            eq8Var.d.h3.O(true);
            eq8Var.Z(true);
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        eq8 eq8Var = this.b;
        switch (b) {
            case 0:
                eq8Var.d0();
                break;
            default:
                eq8Var.finishFragment();
                break;
        }
    }
}
