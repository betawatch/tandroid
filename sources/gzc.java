// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
                alertDialog$Builder.a.U = qf6.M0(2131742758, null);
                a10.u(null, 2131747545, alertDialog$Builder, null);
                break;
            default:
                hzcVar.d0();
                break;
        }
    }
}
