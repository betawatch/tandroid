// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pp2 implements kkc, lkc, by7, xj7 {
    public final /* synthetic */ sp2 a;

    public /* synthetic */ pp2(sp2 sp2Var) {
        this.a = sp2Var;
    }

    @Override // lkc
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(yfcVar, view));
    }

    @Override // xj7
    public final void i(boolean z) {
        sp2 sp2Var = this.a;
        sp2Var.finishFragment();
        sp2Var.getNotificationCenter().k(yt7.L2, Long.valueOf(-sp2Var.c), null, sp2Var.J, Boolean.valueOf(z));
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.c0((yfc) obj);
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        uu5 f = zadVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return zad.b;
    }
}
