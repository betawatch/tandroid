// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class gx0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx0 b;

    public /* synthetic */ gx0(wx0 wx0Var, byte b) {
        this.a = b;
        this.b = wx0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        wx0 wx0Var = this.b;
        switch (b) {
            case 0:
                if (i != -1) {
                    if (i == R.id.menu_collapse_bot) {
                        wx0Var.z0 = true;
                        wx0Var.m(true);
                        break;
                    }
                } else if (!wx0Var.E.A()) {
                    wx0Var.v();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    wx0Var.v();
                    break;
                }
                break;
        }
    }
}
