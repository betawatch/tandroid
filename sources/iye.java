// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iye implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kye b;

    public /* synthetic */ iye(kye kyeVar, byte b) {
        this.a = b;
        this.b = kyeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kye kyeVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kyeVar.getResourceProvider(), kyeVar.getParentActivity());
                alertDialog$Builder.a.X = oo6.M0(2131742567, null);
                w50.v(null, 2131747396, alertDialog$Builder, null);
                break;
            default:
                kyeVar.l0();
                break;
        }
    }
}
