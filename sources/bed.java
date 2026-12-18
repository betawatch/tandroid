// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bed implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ced b;

    public /* synthetic */ bed(ced cedVar, byte b) {
        this.a = b;
        this.b = cedVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ced cedVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cedVar.getResourceProvider(), cedVar.getParentActivity());
                alertDialog$Builder.a.X = on6.M0(2131742640, null);
                y40.v(null, 2131747437, alertDialog$Builder, null);
                break;
            default:
                cedVar.k0();
                break;
        }
    }
}
