// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
