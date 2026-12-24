// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ogd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pgd b;

    public /* synthetic */ ogd(pgd pgdVar, byte b) {
        this.a = b;
        this.b = pgdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pgd pgdVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pgdVar.getResourceProvider(), pgdVar.getParentActivity());
                alertDialog$Builder.a.X = xo6.M0(2131742564, null);
                y50.v(null, 2131747393, alertDialog$Builder, null);
                break;
            default:
                pgdVar.k0();
                break;
        }
    }
}
