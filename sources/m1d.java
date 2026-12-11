// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class m1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n1d b;

    public /* synthetic */ m1d(n1d n1dVar, byte b) {
        this.a = b;
        this.b = n1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n1d n1dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n1dVar.getResourceProvider(), n1dVar.getParentActivity());
                alertDialog$Builder.a.U = jh6.M0(2131742694, null);
                j10.u(null, 2131747489, alertDialog$Builder, null);
                break;
            default:
                n1dVar.e0();
                break;
        }
    }
}
