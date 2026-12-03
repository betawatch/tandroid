// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o91 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ja1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ o91(ja1 ja1Var, int i, byte b) {
        this.a = b;
        this.b = ja1Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ja1 ja1Var = this.b;
        switch (b) {
            case 0:
                ja1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ja1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
