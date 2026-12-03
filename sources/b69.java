// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b69 implements nic, oic {
    public final /* synthetic */ g69 a;

    public /* synthetic */ b69(g69 g69Var) {
        this.a = g69Var;
    }

    @Override // oic
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (becVar.a == 16) {
            Object obj = becVar.H;
            if (!(obj instanceof j69) || !((j69) obj).g) {
                this.a.i0(becVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.g0((bec) obj, (View) obj2);
    }
}
