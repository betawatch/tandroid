// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
