// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp2 implements vkc, wkc, ty7, qk7 {
    public final /* synthetic */ wp2 a;

    public /* synthetic */ tp2(wp2 wp2Var) {
        this.a = wp2Var;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        xv5 f = kbdVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return kbd.b;
    }

    @Override // qk7
    public final void f(boolean z) {
        wp2 wp2Var = this.a;
        wp2Var.finishFragment();
        wp2Var.getNotificationCenter().k(ru7.L2, Long.valueOf(-wp2Var.c), null, wp2Var.J, Boolean.valueOf(z));
    }

    @Override // wkc
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.e0(ggcVar, view));
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((ggc) obj);
    }
}
