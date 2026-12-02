// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
