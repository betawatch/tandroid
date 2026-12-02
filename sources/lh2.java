// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh2 implements ed, thc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oh2 b;

    public /* synthetic */ lh2(oh2 oh2Var, byte b) {
        this.a = b;
        this.b = oh2Var;
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.e0((hdc) obj, (View) obj2);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        oh2 oh2Var = this.b;
        switch (b) {
            case 0:
                oh2Var.f0();
                break;
            case 1:
                oh2Var.finishFragment();
                break;
            default:
                oh2Var.f0();
                break;
        }
    }
}
