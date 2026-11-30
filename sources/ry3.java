// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ry3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy3 b;

    public /* synthetic */ ry3(sy3 sy3Var, byte b) {
        this.a = b;
        this.b = sy3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sy3 sy3Var = this.b;
        switch (b) {
            case 0:
                sy3Var.f.dismiss();
                break;
            default:
                uy3 uy3Var = sy3Var.f;
                uy3Var.dismiss();
                e eVar = uy3Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    mqb.x(null, 2131754428, e31.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
