// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                    m0c.x(null, 2131754428, j41.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
