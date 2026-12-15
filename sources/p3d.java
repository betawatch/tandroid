// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r3d b;

    public /* synthetic */ p3d(r3d r3dVar, byte b) {
        this.a = b;
        this.b = r3dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r3d r3dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, r3dVar.getResourceProvider(), r3dVar.getParentActivity());
                alertDialog$Builder.a.U = hi6.M0(2131742677, null);
                o40.v(null, 2131747473, alertDialog$Builder, null);
                break;
            default:
                r3dVar.e0();
                break;
        }
    }
}
