// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n91 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ia1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ n91(ia1 ia1Var, int i, byte b) {
        this.a = b;
        this.b = ia1Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ia1 ia1Var = this.b;
        switch (b) {
            case 0:
                ia1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ia1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
