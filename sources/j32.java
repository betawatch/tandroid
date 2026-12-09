// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j32 implements c32, elc, flc {
    public final /* synthetic */ p32 a;

    public /* synthetic */ j32(p32 p32Var) {
        this.a = p32Var;
    }

    @Override // c32
    public final float get() {
        p32 p32Var = this.a;
        float bottom = p32Var.L.getBottom();
        em3 em3Var = p32Var.O;
        if (em3Var == null) {
            return bottom;
        }
        return Math.max(bottom, bm.U1(bottom, ((em3Var.getPaddingBottom() + (em3Var.getPaddingTop() + em3Var.getTop())) + em3Var.getMetadata().g.a) - bm.M(14.0f), em3Var.getMetadata().c.a));
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((sgc) obj, (View) obj2);
    }

    @Override // flc
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(sgcVar, view);
        return Boolean.TRUE;
    }
}
