// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qx9 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ux9 b;

    public /* synthetic */ qx9(ux9 ux9Var, byte b) {
        this.a = b;
        this.b = ux9Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        ux9 ux9Var = this.b;
        switch (b) {
            case 0:
                tx9 tx9Var = (tx9) obj;
                ux9Var.I = null;
                ux9Var.F = tx9Var;
                ux9Var.E = tx9Var != null;
                ux9Var.a();
                ux9Var.invalidate();
                zdb zdbVar = ux9Var.b;
                if (zdbVar != null) {
                    zdbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                tx9 tx9Var2 = ux9Var.F;
                if (tx9Var2 != null || eVar == null) {
                    tx9Var2.c(eVar);
                    break;
                }
        }
    }
}
