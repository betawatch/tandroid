// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
