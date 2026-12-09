// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class qf7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qf7(xi7 xi7Var, int i, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                xi7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                xi7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
