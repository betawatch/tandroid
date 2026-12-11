// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q89 implements vkc, wkc {
    public final /* synthetic */ v89 a;

    public /* synthetic */ q89(v89 v89Var) {
        this.a = v89Var;
    }

    @Override // wkc
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (ggcVar.a == 16) {
            Object obj = ggcVar.H;
            if (!(obj instanceof y89) || !((y89) obj).g) {
                this.a.j0(ggcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.h0((ggc) obj, (View) obj2);
    }
}
