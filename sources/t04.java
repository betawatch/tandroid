// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u04 b;

    public /* synthetic */ t04(u04 u04Var, byte b) {
        this.a = b;
        this.b = u04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u04 u04Var = this.b;
        switch (b) {
            case 0:
                u04Var.f.dismiss();
                break;
            default:
                w04 w04Var = u04Var.f;
                w04Var.dismiss();
                e eVar = w04Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    gwb.x(null, 2131754428, m41.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
