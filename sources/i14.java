// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i14 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j14 b;

    public /* synthetic */ i14(j14 j14Var, byte b) {
        this.a = b;
        this.b = j14Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j14 j14Var = this.b;
        switch (b) {
            case 0:
                j14Var.f.dismiss();
                break;
            default:
                l14 l14Var = j14Var.f;
                l14Var.dismiss();
                e eVar = l14Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    j4c.x(null, 2131754428, m41.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
