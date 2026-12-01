// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i59 implements qhc, rhc {
    public final /* synthetic */ n59 a;

    public /* synthetic */ i59(n59 n59Var) {
        this.a = n59Var;
    }

    @Override // rhc
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (fdcVar.a == 16) {
            Object obj = fdcVar.H;
            if (!(obj instanceof q59) || !((q59) obj).g) {
                this.a.h0(fdcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.f0((fdc) obj, (View) obj2);
    }
}
