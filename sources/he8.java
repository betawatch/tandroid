// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class he8 implements te, qk, hb9, m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pe8 b;

    public /* synthetic */ he8(pe8 pe8Var, byte b) {
        this.a = b;
        this.b = pe8Var;
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        pe8 pe8Var = this.b;
        switch (b) {
            case 1:
                pe8Var.q0(i, z);
                break;
            default:
                pe8Var.q0(i, z);
                break;
        }
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        pe8 pe8Var = this.b;
        if (pe8Var.c0) {
            pe8Var.m0(view, pe8Var.N.e.get(i));
            return true;
        }
        if (!(view instanceof id8)) {
            return false;
        }
        vc9 vc9Var = pe8Var.Z;
        boolean z = !((id8) view).d();
        pe8Var.b0 = z;
        vc9Var.d(i, view, z);
        return false;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        pe8 pe8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (pe8Var = this.b).q0) != null && o8Var.isShowing()) {
            pe8Var.q0.d(true);
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        pe8 pe8Var = this.b;
        oe8 oe8Var = pe8Var.x0;
        if (oe8Var != null) {
            oe8Var.f();
        } else {
            pe8Var.j0();
        }
    }
}
