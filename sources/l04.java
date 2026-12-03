// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m04 b;

    public /* synthetic */ l04(m04 m04Var, byte b) {
        this.a = b;
        this.b = m04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m04 m04Var = this.b;
        switch (b) {
            case 0:
                m04Var.f.dismiss();
                break;
            default:
                o04 o04Var = m04Var.f;
                o04Var.dismiss();
                e eVar = o04Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    ttb.x(null, 2131754428, b41.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
