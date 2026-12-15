// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f32 implements y22, anc, bnc {
    public final /* synthetic */ l32 a;

    public /* synthetic */ f32(l32 l32Var) {
        this.a = l32Var;
    }

    @Override // y22
    public final float get() {
        l32 l32Var = this.a;
        float bottom = l32Var.L.getBottom();
        rm3 rm3Var = l32Var.O;
        if (rm3Var == null) {
            return bottom;
        }
        return Math.max(bottom, bm.U1(bottom, ((rm3Var.getPaddingBottom() + (rm3Var.getPaddingTop() + rm3Var.getTop())) + rm3Var.getMetadata().g.a) - bm.M(14.0f), rm3Var.getMetadata().c.a));
    }

    @Override // bnc
    public final Boolean i(kic kicVar, View view, Integer num, Float f, Float f2) {
        this.a.e0(kicVar, view);
        return Boolean.TRUE;
    }

    @Override // anc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.e0((kic) obj, (View) obj2);
    }
}
