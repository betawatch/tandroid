// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j04 b;

    public /* synthetic */ i04(j04 j04Var, byte b) {
        this.a = b;
        this.b = j04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j04 j04Var = this.b;
        switch (b) {
            case 0:
                j04Var.f.dismiss();
                break;
            default:
                l04 l04Var = j04Var.f;
                l04Var.dismiss();
                e eVar = l04Var.l1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    loa.v(null, 2131754428, j41.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
