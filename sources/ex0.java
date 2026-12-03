// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ex0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ux0 b;

    public /* synthetic */ ex0(ux0 ux0Var, byte b) {
        this.a = b;
        this.b = ux0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        ux0 ux0Var = this.b;
        switch (b) {
            case 0:
                if (i != -1) {
                    if (i == R.id.menu_collapse_bot) {
                        ux0Var.z0 = true;
                        ux0Var.m(true);
                        break;
                    }
                } else if (!ux0Var.E.A()) {
                    ux0Var.v();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ux0Var.v();
                    break;
                }
                break;
        }
    }
}
