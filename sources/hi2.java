// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi2 implements vd, elc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki2 b;

    public /* synthetic */ hi2(ki2 ki2Var, byte b) {
        this.a = b;
        this.b = ki2Var;
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.e0((sgc) obj, (View) obj2);
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        ki2 ki2Var = this.b;
        switch (b) {
            case 0:
                ki2Var.f0();
                break;
            case 1:
                ki2Var.finishFragment();
                break;
            default:
                ki2Var.f0();
                break;
        }
    }
}
