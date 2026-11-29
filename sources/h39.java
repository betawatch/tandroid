// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h39 implements pfc, qfc {
    public final /* synthetic */ m39 a;

    public /* synthetic */ h39(m39 m39Var) {
        this.a = m39Var;
    }

    @Override // qfc
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (ebcVar.a == 16) {
            Object obj = ebcVar.H;
            if (!(obj instanceof p39) || !((p39) obj).g) {
                this.a.i0(ebcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.g0((ebc) obj, (View) obj2);
    }
}
