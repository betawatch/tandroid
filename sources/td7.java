// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class td7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ td7(zg7 zg7Var, int i, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                zg7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                zg7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
