// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oz3 b;

    public /* synthetic */ nz3(oz3 oz3Var, byte b) {
        this.a = b;
        this.b = oz3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oz3 oz3Var = this.b;
        switch (b) {
            case 0:
                oz3Var.f.dismiss();
                break;
            default:
                qz3 qz3Var = oz3Var.f;
                qz3Var.dismiss();
                e eVar = qz3Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    yqb.x(null, 2131754428, d41.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
