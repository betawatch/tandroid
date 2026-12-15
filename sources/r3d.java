// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t3d b;

    public /* synthetic */ r3d(t3d t3dVar, byte b) {
        this.a = b;
        this.b = t3dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t3d t3dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t3dVar.getResourceProvider(), t3dVar.getParentActivity());
                alertDialog$Builder.a.U = ii6.M0(2131742677, null);
                o40.v(null, 2131747473, alertDialog$Builder, null);
                break;
            default:
                t3dVar.e0();
                break;
        }
    }
}
