// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
                alertDialog$Builder.a.U = ue6.M0(2131742765, null);
                m00.u(null, 2131747548, alertDialog$Builder, null);
                break;
            default:
                mycVar.d0();
                break;
        }
    }
}
