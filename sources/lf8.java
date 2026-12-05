// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf8 implements nd, pj, jd9, l8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sf8 b;

    public /* synthetic */ lf8(sf8 sf8Var, byte b) {
        this.a = b;
        this.b = sf8Var;
    }

    @Override // jd9
    public final boolean c(int i, View view) {
        sf8 sf8Var = this.b;
        if (sf8Var.Z) {
            sf8Var.f0(view, sf8Var.K.e.get(i));
            return true;
        }
        if (!(view instanceof le8)) {
            return false;
        }
        ye9 ye9Var = sf8Var.W;
        boolean z = !((le8) view).b();
        sf8Var.Y = z;
        ye9Var.d(i, view, z);
        return false;
    }

    @Override // l8
    public final void m(KeyEvent keyEvent) {
        sf8 sf8Var;
        n8 n8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (n8Var = (sf8Var = this.b).n0) != null && n8Var.isShowing()) {
            sf8Var.n0.d(true);
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        sf8 sf8Var = this.b;
        rf8 rf8Var = sf8Var.u0;
        if (rf8Var != null) {
            rf8Var.j();
        } else {
            sf8Var.c0();
        }
    }

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        sf8 sf8Var = this.b;
        switch (b) {
            case 1:
                sf8Var.j0(i, z);
                break;
            default:
                sf8Var.j0(i, z);
                break;
        }
    }
}
