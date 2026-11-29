// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ewc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gwc b;

    public /* synthetic */ ewc(gwc gwcVar, byte b) {
        this.a = b;
        this.b = gwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gwc gwcVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gwcVar.getResourceProvider(), gwcVar.getParentActivity());
                alertDialog$Builder.a.U = nd6.M0(2131742743, null);
                b10.u(null, 2131747526, alertDialog$Builder, null);
                break;
            default:
                gwcVar.d0();
                break;
        }
    }
}
