// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
