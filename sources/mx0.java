// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class mx0 extends e6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy0 b;

    public /* synthetic */ mx0(cy0 cy0Var, byte b) {
        this.a = b;
        this.b = cy0Var;
    }

    @Override // e6
    public final void b(int i) {
        byte b = this.a;
        cy0 cy0Var = this.b;
        switch (b) {
            case 0:
                if (i != -1) {
                    if (i == R.id.menu_collapse_bot) {
                        cy0Var.C0 = true;
                        cy0Var.m(true);
                        break;
                    }
                } else if (!cy0Var.H.A()) {
                    cy0Var.v();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    cy0Var.v();
                    break;
                }
                break;
        }
    }
}
