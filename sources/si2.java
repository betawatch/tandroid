// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si2 implements vd, omc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi2 b;

    public /* synthetic */ si2(wi2 wi2Var, byte b) {
        this.a = b;
        this.b = wi2Var;
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.f0((zhc) obj, (View) obj2);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        wi2 wi2Var = this.b;
        switch (b) {
            case 0:
                wi2Var.g0();
                break;
            case 1:
                wi2Var.finishFragment();
                break;
            default:
                wi2Var.g0();
                break;
        }
    }
}
