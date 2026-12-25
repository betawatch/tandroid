// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class bz0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz0 b;

    public /* synthetic */ bz0(rz0 rz0Var, byte b) {
        this.a = b;
        this.b = rz0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        rz0 rz0Var = this.b;
        switch (b) {
            case 0:
                if (i != -1) {
                    if (i == R.id.menu_collapse_bot) {
                        rz0Var.C0 = true;
                        rz0Var.m(true);
                        break;
                    }
                } else if (!rz0Var.H.A()) {
                    rz0Var.v();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    rz0Var.v();
                    break;
                }
                break;
        }
    }
}
