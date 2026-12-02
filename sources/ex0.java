// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
