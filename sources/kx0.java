// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class kx0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ay0 b;

    public /* synthetic */ kx0(ay0 ay0Var, byte b) {
        this.a = b;
        this.b = ay0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        ay0 ay0Var = this.b;
        switch (b) {
            case 0:
                if (i != -1) {
                    if (i == R.id.menu_collapse_bot) {
                        ay0Var.z0 = true;
                        ay0Var.m(true);
                        break;
                    }
                } else if (!ay0Var.E.A()) {
                    ay0Var.v();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ay0Var.v();
                    break;
                }
                break;
        }
    }
}
