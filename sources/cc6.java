// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cc6 implements k8, re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc6 b;

    public /* synthetic */ cc6(jc6 jc6Var, byte b) {
        this.a = b;
        this.b = jc6Var;
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            jc6 jc6Var = this.b;
            if (jc6Var.s.isShowing()) {
                jc6Var.s.d(true);
            }
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        jc6 jc6Var = this.b;
        switch (b) {
            case 1:
                ic6 ic6Var = jc6Var.r;
                if (ic6Var != null) {
                    ic6Var.e();
                    break;
                }
                break;
            default:
                ic6 ic6Var2 = jc6Var.r;
                if (ic6Var2 != null) {
                    ic6Var2.m();
                    break;
                }
                break;
        }
    }
}
