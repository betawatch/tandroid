// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class gzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hzc b;

    public /* synthetic */ gzc(hzc hzcVar, byte b) {
        this.a = b;
        this.b = hzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hzc hzcVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hzcVar.getResourceProvider(), hzcVar.getParentActivity());
                alertDialog$Builder.a.U = pf6.M0(2131742761, null);
                z00.u(null, 2131747545, alertDialog$Builder, null);
                break;
            default:
                hzcVar.d0();
                break;
        }
    }
}
