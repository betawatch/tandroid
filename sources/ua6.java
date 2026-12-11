// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua6 implements m8, ud {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bb6 b;

    public /* synthetic */ ua6(bb6 bb6Var, byte b) {
        this.a = b;
        this.b = bb6Var;
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            bb6 bb6Var = this.b;
            if (bb6Var.s.isShowing()) {
                bb6Var.s.d(true);
            }
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        bb6 bb6Var = this.b;
        switch (b) {
            case 1:
                ab6 ab6Var = bb6Var.r;
                if (ab6Var != null) {
                    ab6Var.e();
                    break;
                }
                break;
            default:
                ab6 ab6Var2 = bb6Var.r;
                if (ab6Var2 != null) {
                    ab6Var2.h();
                    break;
                }
                break;
        }
    }
}
