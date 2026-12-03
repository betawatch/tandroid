// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class td7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ td7(ah7 ah7Var, int i, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                ah7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ah7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
