// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iw9 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mw9 b;

    public /* synthetic */ iw9(mw9 mw9Var, byte b) {
        this.a = b;
        this.b = mw9Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        mw9 mw9Var = this.b;
        switch (b) {
            case 0:
                lw9 lw9Var = (lw9) obj;
                mw9Var.I = null;
                mw9Var.F = lw9Var;
                mw9Var.E = lw9Var != null;
                mw9Var.a();
                mw9Var.invalidate();
                tcb tcbVar = mw9Var.b;
                if (tcbVar != null) {
                    tcbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                lw9 lw9Var2 = mw9Var.F;
                if (lw9Var2 != null || eVar == null) {
                    lw9Var2.c(eVar);
                    break;
                }
        }
    }
}
