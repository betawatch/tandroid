// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ty9 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xy9 b;

    public /* synthetic */ ty9(xy9 xy9Var, byte b) {
        this.a = b;
        this.b = xy9Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        xy9 xy9Var = this.b;
        switch (b) {
            case 0:
                wy9 wy9Var = (wy9) obj;
                xy9Var.I = null;
                xy9Var.F = wy9Var;
                xy9Var.E = wy9Var != null;
                xy9Var.a();
                xy9Var.invalidate();
                efb efbVar = xy9Var.b;
                if (efbVar != null) {
                    efbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                wy9 wy9Var2 = xy9Var.F;
                if (wy9Var2 != null || eVar == null) {
                    wy9Var2.c(eVar);
                    break;
                }
        }
    }
}
