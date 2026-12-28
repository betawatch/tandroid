// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh8 implements re, ok, af9, k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sh8 b;

    public /* synthetic */ lh8(sh8 sh8Var, byte b) {
        this.a = b;
        this.b = sh8Var;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        sh8 sh8Var = this.b;
        switch (b) {
            case 1:
                sh8Var.r0(i, z);
                break;
            default:
                sh8Var.r0(i, z);
                break;
        }
    }

    @Override // af9
    public final boolean f(int i, View view) {
        sh8 sh8Var = this.b;
        if (sh8Var.c0) {
            sh8Var.n0(view, sh8Var.N.e.get(i));
            return true;
        }
        if (!(view instanceof lg8)) {
            return false;
        }
        og9 og9Var = sh8Var.Z;
        boolean z = !((lg8) view).d();
        sh8Var.b0 = z;
        og9Var.d(i, view, z);
        return false;
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        sh8 sh8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (sh8Var = this.b).q0) != null && m8Var.isShowing()) {
            sh8Var.q0.d(true);
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        sh8 sh8Var = this.b;
        rh8 rh8Var = sh8Var.x0;
        if (rh8Var != null) {
            rh8Var.b();
        } else {
            sh8Var.k0();
        }
    }
}
