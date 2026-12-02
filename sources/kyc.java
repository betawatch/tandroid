// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ myc b;

    public /* synthetic */ kyc(myc mycVar, byte b) {
        this.a = b;
        this.b = mycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        myc mycVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mycVar.getResourceProvider(), mycVar.getParentActivity());
                alertDialog$Builder.a.U = ue6.M0(2131742762, null);
                m00.u(null, 2131747545, alertDialog$Builder, null);
                break;
            default:
                mycVar.d0();
                break;
        }
    }
}
