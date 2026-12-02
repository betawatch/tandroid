// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
