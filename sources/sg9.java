// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg9 implements wvc, xvc {
    public final /* synthetic */ xg9 a;

    public /* synthetic */ sg9(xg9 xg9Var) {
        this.a = xg9Var;
    }

    @Override // xvc
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (zqcVar.a == 16) {
            Object obj = zqcVar.H;
            if (!(obj instanceof ah9) || !((ah9) obj).g) {
                this.a.p0(zqcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.n0((zqc) obj, (View) obj2);
    }
}
