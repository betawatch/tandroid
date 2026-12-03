// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a96 implements nd, k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h96 b;

    public /* synthetic */ a96(h96 h96Var, byte b) {
        this.a = b;
        this.b = h96Var;
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            h96 h96Var = this.b;
            if (h96Var.s.isShowing()) {
                h96Var.s.d(true);
            }
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        h96 h96Var = this.b;
        switch (b) {
            case 0:
                g96 g96Var = h96Var.r;
                if (g96Var != null) {
                    g96Var.i();
                    break;
                }
                break;
            default:
                g96 g96Var2 = h96Var.r;
                if (g96Var2 != null) {
                    g96Var2.e();
                    break;
                }
                break;
        }
    }
}
