// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gzc b;

    public /* synthetic */ fzc(gzc gzcVar, byte b) {
        this.a = b;
        this.b = gzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gzc gzcVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gzcVar.getResourceProvider(), gzcVar.getParentActivity());
                alertDialog$Builder.a.U = of6.M0(2131742761, null);
                z00.u(null, 2131747545, alertDialog$Builder, null);
                break;
            default:
                gzcVar.d0();
                break;
        }
    }
}
