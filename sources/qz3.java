// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz3 b;

    public /* synthetic */ qz3(rz3 rz3Var, byte b) {
        this.a = b;
        this.b = rz3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rz3 rz3Var = this.b;
        switch (b) {
            case 0:
                rz3Var.f.dismiss();
                break;
            default:
                tz3 tz3Var = rz3Var.f;
                tz3Var.dismiss();
                e eVar = tz3Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    psb.y(null, 2131754428, p31.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
