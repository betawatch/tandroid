// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jz9 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz9 b;

    public /* synthetic */ jz9(nz9 nz9Var, byte b) {
        this.a = b;
        this.b = nz9Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        nz9 nz9Var = this.b;
        switch (b) {
            case 0:
                mz9 mz9Var = (mz9) obj;
                nz9Var.I = null;
                nz9Var.F = mz9Var;
                nz9Var.E = mz9Var != null;
                nz9Var.a();
                nz9Var.invalidate();
                xfb xfbVar = nz9Var.b;
                if (xfbVar != null) {
                    xfbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                mz9 mz9Var2 = nz9Var.F;
                if (mz9Var2 != null || eVar == null) {
                    mz9Var2.c(eVar);
                    break;
                }
        }
    }
}
