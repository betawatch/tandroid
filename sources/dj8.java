// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj8 implements re, ok, sg9, k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj8 b;

    public /* synthetic */ dj8(kj8 kj8Var, byte b) {
        this.a = b;
        this.b = kj8Var;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        kj8 kj8Var = this.b;
        switch (b) {
            case 1:
                kj8Var.r0(i, z);
                break;
            default:
                kj8Var.r0(i, z);
                break;
        }
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        kj8 kj8Var = this.b;
        if (kj8Var.c0) {
            kj8Var.n0(view, kj8Var.N.e.get(i));
            return true;
        }
        if (!(view instanceof ei8)) {
            return false;
        }
        gi9 gi9Var = kj8Var.Z;
        boolean z = !((ei8) view).d();
        kj8Var.b0 = z;
        gi9Var.d(i, view, z);
        return false;
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        kj8 kj8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (kj8Var = this.b).q0) != null && m8Var.isShowing()) {
            kj8Var.q0.d(true);
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        kj8 kj8Var = this.b;
        jj8 jj8Var = kj8Var.x0;
        if (jj8Var != null) {
            jj8Var.b();
        } else {
            kj8Var.k0();
        }
    }
}
