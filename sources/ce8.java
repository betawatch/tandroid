// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce8 implements md, oj, bc9, k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ je8 b;

    public /* synthetic */ ce8(je8 je8Var, byte b) {
        this.a = b;
        this.b = je8Var;
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        je8 je8Var = this.b;
        if (je8Var.Z) {
            je8Var.f0(view, je8Var.K.e.get(i));
            return true;
        }
        if (!(view instanceof cd8)) {
            return false;
        }
        sd9 sd9Var = je8Var.W;
        boolean z = !((cd8) view).b();
        je8Var.Y = z;
        sd9Var.d(i, view, z);
        return false;
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        je8 je8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (je8Var = this.b).n0) != null && m8Var.isShowing()) {
            je8Var.n0.d(true);
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        je8 je8Var = this.b;
        ie8 ie8Var = je8Var.u0;
        if (ie8Var != null) {
            ie8Var.b();
        } else {
            je8Var.c0();
        }
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        je8 je8Var = this.b;
        switch (b) {
            case 1:
                je8Var.j0(i, z);
                break;
            default:
                je8Var.j0(i, z);
                break;
        }
    }
}
