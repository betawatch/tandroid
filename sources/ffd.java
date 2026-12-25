// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ffd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hfd b;

    public /* synthetic */ ffd(hfd hfdVar, byte b) {
        this.a = b;
        this.b = hfdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hfd hfdVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hfdVar.getResourceProvider(), hfdVar.getParentActivity());
                alertDialog$Builder.a.X = uo6.M0(2131742567, null);
                y50.v(null, 2131747396, alertDialog$Builder, null);
                break;
            default:
                hfdVar.k0();
                break;
        }
    }
}
