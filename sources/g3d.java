// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3d b;

    public /* synthetic */ g3d(h3d h3dVar, byte b) {
        this.a = b;
        this.b = h3dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h3d h3dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h3dVar.getResourceProvider(), h3dVar.getParentActivity());
                alertDialog$Builder.a.U = fi6.M0(2131742677, null);
                o40.v(null, 2131747473, alertDialog$Builder, null);
                break;
            default:
                h3dVar.e0();
                break;
        }
    }
}
