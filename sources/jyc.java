// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lyc b;

    public /* synthetic */ jyc(lyc lycVar, byte b) {
        this.a = b;
        this.b = lycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lyc lycVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, lycVar.getResourceProvider(), lycVar.getParentActivity());
                alertDialog$Builder.a.U = ve6.M0(2131742767, null);
                m00.u(null, 2131747550, alertDialog$Builder, null);
                break;
            default:
                lycVar.c0();
                break;
        }
    }
}
