// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
