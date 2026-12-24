// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class in7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ in7(pq7 pq7Var, int i, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                pq7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                pq7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
