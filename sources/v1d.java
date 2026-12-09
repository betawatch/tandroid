// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w1d b;

    public /* synthetic */ v1d(w1d w1dVar, byte b) {
        this.a = b;
        this.b = w1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w1d w1dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w1dVar.getResourceProvider(), w1dVar.getParentActivity());
                alertDialog$Builder.a.U = kh6.M0(2131742708, null);
                k10.u(null, 2131747497, alertDialog$Builder, null);
                break;
            default:
                w1dVar.d0();
                break;
        }
    }
}
