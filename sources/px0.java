// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class px0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy0 b;

    public /* synthetic */ px0(fy0 fy0Var, byte b) {
        this.a = b;
        this.b = fy0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        fy0 fy0Var = this.b;
        switch (b) {
            case 0:
                if (i != -1) {
                    if (i == R.id.menu_collapse_bot) {
                        fy0Var.z0 = true;
                        fy0Var.m(true);
                        break;
                    }
                } else if (!fy0Var.E.A()) {
                    fy0Var.v();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    fy0Var.v();
                    break;
                }
                break;
        }
    }
}
