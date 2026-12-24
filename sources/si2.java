// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si2 implements vd, aqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi2 b;

    public /* synthetic */ si2(wi2 wi2Var, byte b) {
        this.a = b;
        this.b = wi2Var;
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.e0((ykc) obj, (View) obj2);
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        wi2 wi2Var = this.b;
        switch (b) {
            case 0:
                wi2Var.f0();
                break;
            case 1:
                wi2Var.finishFragment();
                break;
            default:
                wi2Var.f0();
                break;
        }
    }
}
