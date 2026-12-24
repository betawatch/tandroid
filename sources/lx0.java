// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class lx0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ by0 b;

    public /* synthetic */ lx0(by0 by0Var, byte b) {
        this.a = b;
        this.b = by0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        by0 by0Var = this.b;
        switch (b) {
            case 0:
                if (i != -1) {
                    if (i == R.id.menu_collapse_bot) {
                        by0Var.z0 = true;
                        by0Var.m(true);
                        break;
                    }
                } else if (!by0Var.E.A()) {
                    by0Var.v();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    by0Var.v();
                    break;
                }
                break;
        }
    }
}
