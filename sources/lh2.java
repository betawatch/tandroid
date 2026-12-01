// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh2 implements ed, qhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oh2 b;

    public /* synthetic */ lh2(oh2 oh2Var, byte b) {
        this.a = b;
        this.b = oh2Var;
    }

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.d0((fdc) obj, (View) obj2);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        oh2 oh2Var = this.b;
        switch (b) {
            case 0:
                oh2Var.e0();
                break;
            case 1:
                oh2Var.finishFragment();
                break;
            default:
                oh2Var.e0();
                break;
        }
    }
}
