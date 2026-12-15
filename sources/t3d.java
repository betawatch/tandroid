// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v3d b;

    public /* synthetic */ t3d(v3d v3dVar, byte b) {
        this.a = b;
        this.b = v3dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v3d v3dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v3dVar.getResourceProvider(), v3dVar.getParentActivity());
                alertDialog$Builder.a.U = ki6.M0(2131742677, null);
                o40.v(null, 2131747473, alertDialog$Builder, null);
                break;
            default:
                v3dVar.e0();
                break;
        }
    }
}
