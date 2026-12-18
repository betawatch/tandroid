// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e44 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f44 b;

    public /* synthetic */ e44(f44 f44Var, byte b) {
        this.a = b;
        this.b = f44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f44 f44Var = this.b;
        switch (b) {
            case 0:
                f44Var.f.dismiss();
                break;
            default:
                h44 h44Var = f44Var.f;
                h44Var.dismiss();
                e eVar = h44Var.l1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    cyb.v(null, 2131754428, d51.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
