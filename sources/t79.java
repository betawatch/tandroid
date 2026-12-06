// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class t79 implements kkc, lkc {
    public final /* synthetic */ z79 a;

    public /* synthetic */ t79(z79 z79Var) {
        this.a = z79Var;
    }

    @Override // lkc
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (yfcVar.a == 16) {
            Object obj = yfcVar.H;
            if (!(obj instanceof c89) || !((c89) obj).g) {
                this.a.i0(yfcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.g0((yfc) obj, (View) obj2);
    }
}
