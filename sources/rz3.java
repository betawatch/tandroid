// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz3 b;

    public /* synthetic */ rz3(sz3 sz3Var, byte b) {
        this.a = b;
        this.b = sz3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sz3 sz3Var = this.b;
        switch (b) {
            case 0:
                sz3Var.f.dismiss();
                break;
            default:
                uz3 uz3Var = sz3Var.f;
                uz3Var.dismiss();
                e eVar = uz3Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    nsb.y(null, 2131754428, p31.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
