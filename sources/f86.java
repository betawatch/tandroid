// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f86 implements ed, k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m86 b;

    public /* synthetic */ f86(m86 m86Var, byte b) {
        this.a = b;
        this.b = m86Var;
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            m86 m86Var = this.b;
            if (m86Var.s.isShowing()) {
                m86Var.s.d(true);
            }
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        m86 m86Var = this.b;
        switch (b) {
            case 0:
                l86 l86Var = m86Var.r;
                if (l86Var != null) {
                    l86Var.h();
                    break;
                }
                break;
            default:
                l86 l86Var2 = m86Var.r;
                if (l86Var2 != null) {
                    l86Var2.e();
                    break;
                }
                break;
        }
    }
}
