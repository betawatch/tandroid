// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class de8 implements md, oj, cc9, k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ke8 b;

    public /* synthetic */ de8(ke8 ke8Var, byte b) {
        this.a = b;
        this.b = ke8Var;
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        ke8 ke8Var = this.b;
        if (ke8Var.Z) {
            ke8Var.f0(view, ke8Var.K.e.get(i));
            return true;
        }
        if (!(view instanceof dd8)) {
            return false;
        }
        td9 td9Var = ke8Var.W;
        boolean z = !((dd8) view).b();
        ke8Var.Y = z;
        td9Var.d(i, view, z);
        return false;
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        ke8 ke8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (ke8Var = this.b).n0) != null && m8Var.isShowing()) {
            ke8Var.n0.d(true);
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        ke8 ke8Var = this.b;
        je8 je8Var = ke8Var.u0;
        if (je8Var != null) {
            je8Var.b();
        } else {
            ke8Var.c0();
        }
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        ke8 ke8Var = this.b;
        switch (b) {
            case 1:
                ke8Var.j0(i, z);
                break;
            default:
                ke8Var.j0(i, z);
                break;
        }
    }
}
