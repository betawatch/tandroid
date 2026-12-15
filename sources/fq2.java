// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq2 implements anc, bnc, yz7, tl7 {
    public final /* synthetic */ iq2 a;

    public /* synthetic */ fq2(iq2 iq2Var) {
        this.a = iq2Var;
    }

    @Override // bnc
    public final Boolean i(kic kicVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.e0(kicVar, view));
    }

    @Override // anc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((kic) obj);
    }

    @Override // tl7
    public final void n(boolean z) {
        iq2 iq2Var = this.a;
        iq2Var.finishFragment();
        iq2Var.getNotificationCenter().k(uv7.L2, Long.valueOf(-iq2Var.c), null, iq2Var.J, Boolean.valueOf(z));
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        xw5 f = rddVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return rdd.b;
    }
}
