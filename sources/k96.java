// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k96 implements nd, l8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r96 b;

    public /* synthetic */ k96(r96 r96Var, byte b) {
        this.a = b;
        this.b = r96Var;
    }

    @Override // l8
    public final void m(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            r96 r96Var = this.b;
            if (r96Var.s.isShowing()) {
                r96Var.s.d(true);
            }
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        r96 r96Var = this.b;
        switch (b) {
            case 0:
                q96 q96Var = r96Var.r;
                if (q96Var != null) {
                    q96Var.h();
                    break;
                }
                break;
            default:
                q96 q96Var2 = r96Var.r;
                if (q96Var2 != null) {
                    q96Var2.e();
                    break;
                }
                break;
        }
    }
}
