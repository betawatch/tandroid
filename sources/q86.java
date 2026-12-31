// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class q86 implements m8, te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w86 b;

    public /* synthetic */ q86(w86 w86Var, byte b) {
        this.a = b;
        this.b = w86Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            w86 w86Var = this.b;
            if (w86Var.s.isShowing()) {
                w86Var.s.d(true);
            }
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        w86 w86Var = this.b;
        switch (b) {
            case 1:
                v86 v86Var = w86Var.r;
                if (v86Var != null) {
                    v86Var.i();
                    break;
                }
                break;
            default:
                v86 v86Var2 = w86Var.r;
                if (v86Var2 != null) {
                    v86Var2.s();
                    break;
                }
                break;
        }
    }
}
