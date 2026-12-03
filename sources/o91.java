// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
