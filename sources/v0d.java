// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v0d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w0d b;

    public /* synthetic */ v0d(w0d w0dVar, byte b) {
        this.a = b;
        this.b = w0dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w0d w0dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w0dVar.getResourceProvider(), w0dVar.getParentActivity());
                alertDialog$Builder.a.U = ag6.M0(2131742716, null);
                a10.u(null, 2131747505, alertDialog$Builder, null);
                break;
            default:
                w0dVar.d0();
                break;
        }
    }
}
