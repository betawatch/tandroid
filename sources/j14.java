// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j14 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k14 b;

    public /* synthetic */ j14(k14 k14Var, byte b) {
        this.a = b;
        this.b = k14Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k14 k14Var = this.b;
        switch (b) {
            case 0:
                k14Var.f.dismiss();
                break;
            default:
                m14 m14Var = k14Var.f;
                m14Var.dismiss();
                e eVar = m14Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    n4c.x(null, 2131754428, m41.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
