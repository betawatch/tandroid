// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class sw0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix0 b;

    public /* synthetic */ sw0(ix0 ix0Var, byte b) {
        this.a = b;
        this.b = ix0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        ix0 ix0Var = this.b;
        switch (b) {
            case 0:
                if (i != -1) {
                    if (i == R.id.menu_collapse_bot) {
                        ix0Var.z0 = true;
                        ix0Var.m(true);
                        break;
                    }
                } else if (!ix0Var.E.A()) {
                    ix0Var.v();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ix0Var.v();
                    break;
                }
                break;
        }
    }
}
