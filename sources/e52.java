// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e52 implements x42, iyc, jyc {
    public final /* synthetic */ k52 a;

    public /* synthetic */ e52(k52 k52Var) {
        this.a = k52Var;
    }

    @Override // jyc
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(htcVar, view);
        return Boolean.TRUE;
    }

    @Override // x42
    public final float get() {
        k52 k52Var = this.a;
        float bottom = k52Var.O.getBottom();
        jq3 jq3Var = k52Var.R;
        if (jq3Var == null) {
            return bottom;
        }
        return Math.max(bottom, cn.V1(bottom, ((jq3Var.getPaddingBottom() + (jq3Var.getPaddingTop() + jq3Var.getTop())) + jq3Var.getMetadata().g.a) - cn.M(14.0f), jq3Var.getMetadata().c.a));
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((htc) obj, (View) obj2);
    }
}
