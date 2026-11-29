// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sw9 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww9 b;

    public /* synthetic */ sw9(ww9 ww9Var, byte b) {
        this.a = b;
        this.b = ww9Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        ww9 ww9Var = this.b;
        switch (b) {
            case 0:
                vw9 vw9Var = (vw9) obj;
                ww9Var.I = null;
                ww9Var.F = vw9Var;
                ww9Var.E = vw9Var != null;
                ww9Var.a();
                ww9Var.invalidate();
                bdb bdbVar = ww9Var.b;
                if (bdbVar != null) {
                    bdbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                vw9 vw9Var2 = ww9Var.F;
                if (vw9Var2 != null || eVar == null) {
                    vw9Var2.c(eVar);
                    break;
                }
        }
    }
}
