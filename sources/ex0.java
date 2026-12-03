// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
