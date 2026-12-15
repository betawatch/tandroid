// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g14 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h14 b;

    public /* synthetic */ g14(h14 h14Var, byte b) {
        this.a = b;
        this.b = h14Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h14 h14Var = this.b;
        switch (b) {
            case 0:
                h14Var.f.dismiss();
                break;
            default:
                j14 j14Var = h14Var.f;
                j14Var.dismiss();
                e eVar = j14Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    c4c.x(null, 2131754428, m41.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
