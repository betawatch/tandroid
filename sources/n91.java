// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
