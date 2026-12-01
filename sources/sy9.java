// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sy9 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wy9 b;

    public /* synthetic */ sy9(wy9 wy9Var, byte b) {
        this.a = b;
        this.b = wy9Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        wy9 wy9Var = this.b;
        switch (b) {
            case 0:
                vy9 vy9Var = (vy9) obj;
                wy9Var.I = null;
                wy9Var.F = vy9Var;
                wy9Var.E = vy9Var != null;
                wy9Var.a();
                wy9Var.invalidate();
                dfb dfbVar = wy9Var.b;
                if (dfbVar != null) {
                    dfbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                vy9 vy9Var2 = wy9Var.F;
                if (vy9Var2 != null || eVar == null) {
                    vy9Var2.c(eVar);
                    break;
                }
        }
    }
}
