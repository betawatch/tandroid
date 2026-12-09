// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w04 b;

    public /* synthetic */ v04(w04 w04Var, byte b) {
        this.a = b;
        this.b = w04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w04 w04Var = this.b;
        switch (b) {
            case 0:
                w04Var.f.dismiss();
                break;
            default:
                y04 y04Var = w04Var.f;
                y04Var.dismiss();
                e eVar = y04Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    kwb.x(null, 2131754428, m41.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
