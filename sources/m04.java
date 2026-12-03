// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n04 b;

    public /* synthetic */ m04(n04 n04Var, byte b) {
        this.a = b;
        this.b = n04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n04 n04Var = this.b;
        switch (b) {
            case 0:
                n04Var.f.dismiss();
                break;
            default:
                p04 p04Var = n04Var.f;
                p04Var.dismiss();
                e eVar = p04Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    zzb.x(null, 2131754428, c41.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
