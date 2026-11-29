// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q91 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ka1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ q91(ka1 ka1Var, int i, byte b) {
        this.a = b;
        this.b = ka1Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ka1 ka1Var = this.b;
        switch (b) {
            case 0:
                ka1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ka1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
