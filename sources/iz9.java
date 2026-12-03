// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iz9 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mz9 b;

    public /* synthetic */ iz9(mz9 mz9Var, byte b) {
        this.a = b;
        this.b = mz9Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        mz9 mz9Var = this.b;
        switch (b) {
            case 0:
                lz9 lz9Var = (lz9) obj;
                mz9Var.I = null;
                mz9Var.F = lz9Var;
                mz9Var.E = lz9Var != null;
                mz9Var.a();
                mz9Var.invalidate();
                wfb wfbVar = mz9Var.b;
                if (wfbVar != null) {
                    wfbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                lz9 lz9Var2 = mz9Var.F;
                if (lz9Var2 != null || eVar == null) {
                    lz9Var2.c(eVar);
                    break;
                }
        }
    }
}
