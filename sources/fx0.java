// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class fx0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx0 b;

    public /* synthetic */ fx0(vx0 vx0Var, byte b) {
        this.a = b;
        this.b = vx0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        vx0 vx0Var = this.b;
        switch (b) {
            case 0:
                if (i != -1) {
                    if (i == R.id.menu_collapse_bot) {
                        vx0Var.z0 = true;
                        vx0Var.m(true);
                        break;
                    }
                } else if (!vx0Var.E.A()) {
                    vx0Var.v();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    vx0Var.v();
                    break;
                }
                break;
        }
    }
}
