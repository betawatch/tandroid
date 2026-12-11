// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi2 implements ud, vkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki2 b;

    public /* synthetic */ gi2(ki2 ki2Var, byte b) {
        this.a = b;
        this.b = ki2Var;
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.f0((ggc) obj, (View) obj2);
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        ki2 ki2Var = this.b;
        switch (b) {
            case 0:
                ki2Var.g0();
                break;
            case 1:
                ki2Var.finishFragment();
                break;
            default:
                ki2Var.g0();
                break;
        }
    }
}
