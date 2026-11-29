// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class tb7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ tb7(ye7 ye7Var, int i, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                ye7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ye7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
