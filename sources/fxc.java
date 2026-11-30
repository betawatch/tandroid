// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hxc b;

    public /* synthetic */ fxc(hxc hxcVar, byte b) {
        this.a = b;
        this.b = hxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hxc hxcVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hxcVar.getResourceProvider(), hxcVar.getParentActivity());
                alertDialog$Builder.a.U = xd6.M0(2131742767, null);
                b00.u(null, 2131747550, alertDialog$Builder, null);
                break;
            default:
                hxcVar.c0();
                break;
        }
    }
}
