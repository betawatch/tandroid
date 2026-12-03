// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c69 implements oic, pic {
    public final /* synthetic */ h69 a;

    public /* synthetic */ c69(h69 h69Var) {
        this.a = h69Var;
    }

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (cecVar.a == 16) {
            Object obj = cecVar.H;
            if (!(obj instanceof k69) || !((k69) obj).g) {
                this.a.i0(cecVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.g0((cec) obj, (View) obj2);
    }
}
