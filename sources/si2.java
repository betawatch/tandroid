// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si2 implements vd, anc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi2 b;

    public /* synthetic */ si2(wi2 wi2Var, byte b) {
        this.a = b;
        this.b = wi2Var;
    }

    @Override // anc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.f0((kic) obj, (View) obj2);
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
