// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h42 implements a42, wvc, xvc {
    public final /* synthetic */ n42 a;

    public /* synthetic */ h42(n42 n42Var) {
        this.a = n42Var;
    }

    @Override // xvc
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(zqcVar, view);
        return Boolean.TRUE;
    }

    @Override // a42
    public final float get() {
        n42 n42Var = this.a;
        float bottom = n42Var.O.getBottom();
        ep3 ep3Var = n42Var.R;
        if (ep3Var == null) {
            return bottom;
        }
        return Math.max(bottom, cm.U1(bottom, ((ep3Var.getPaddingBottom() + (ep3Var.getPaddingTop() + ep3Var.getTop())) + ep3Var.getMetadata().g.a) - cm.M(14.0f), ep3Var.getMetadata().c.a));
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((zqc) obj, (View) obj2);
    }
}
