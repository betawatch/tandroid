// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b32 implements u22, oic, pic {
    public final /* synthetic */ h32 a;

    public /* synthetic */ b32(h32 h32Var) {
        this.a = h32Var;
    }

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(cecVar, view);
        return Boolean.TRUE;
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((cec) obj, (View) obj2);
    }

    @Override // u22
    public final float get() {
        h32 h32Var = this.a;
        float bottom = h32Var.L.getBottom();
        vl3 vl3Var = h32Var.O;
        if (vl3Var == null) {
            return bottom;
        }
        return Math.max(bottom, pl.T1(bottom, ((vl3Var.getPaddingBottom() + (vl3Var.getPaddingTop() + vl3Var.getTop())) + vl3Var.getMetadata().g.a) - pl.M(14.0f), vl3Var.getMetadata().c.a));
    }
}
