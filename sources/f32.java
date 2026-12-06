// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class f32 implements y22, kkc, lkc {
    public final /* synthetic */ l32 a;

    public /* synthetic */ f32(l32 l32Var) {
        this.a = l32Var;
    }

    @Override // y22
    public final float get() {
        l32 l32Var = this.a;
        float bottom = l32Var.L.getBottom();
        am3 am3Var = l32Var.O;
        if (am3Var == null) {
            return bottom;
        }
        return Math.max(bottom, ul.T1(bottom, ((am3Var.getPaddingBottom() + (am3Var.getPaddingTop() + am3Var.getTop())) + am3Var.getMetadata().g.a) - ul.M(14.0f), am3Var.getMetadata().c.a));
    }

    @Override // lkc
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(yfcVar, view);
        return Boolean.TRUE;
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((yfc) obj, (View) obj2);
    }
}
