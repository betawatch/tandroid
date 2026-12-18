// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class dy0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty0 b;

    public /* synthetic */ dy0(ty0 ty0Var, byte b) {
        this.a = b;
        this.b = ty0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        ty0 ty0Var = this.b;
        switch (b) {
            case 0:
                if (i != -1) {
                    if (i == R.id.menu_collapse_bot) {
                        ty0Var.C0 = true;
                        ty0Var.m(true);
                        break;
                    }
                } else if (!ty0Var.H.A()) {
                    ty0Var.v();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ty0Var.v();
                    break;
                }
                break;
        }
    }
}
