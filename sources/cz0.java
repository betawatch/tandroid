// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class cz0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz0 b;

    public /* synthetic */ cz0(sz0 sz0Var, byte b) {
        this.a = b;
        this.b = sz0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        sz0 sz0Var = this.b;
        switch (b) {
            case 0:
                if (i != -1) {
                    if (i == R.id.menu_collapse_bot) {
                        sz0Var.C0 = true;
                        sz0Var.m(true);
                        break;
                    }
                } else if (!sz0Var.H.A()) {
                    sz0Var.v();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    sz0Var.v();
                    break;
                }
                break;
        }
    }
}
