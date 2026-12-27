// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e54 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f54 b;

    public /* synthetic */ e54(f54 f54Var, byte b) {
        this.a = b;
        this.b = f54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f54 f54Var = this.b;
        switch (b) {
            case 0:
                f54Var.f.dismiss();
                break;
            default:
                h54 h54Var = f54Var.f;
                h54Var.dismiss();
                e eVar = h54Var.l1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    uwb.v(null, 2131754428, w51.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
