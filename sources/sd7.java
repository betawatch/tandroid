// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class sd7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ sd7(yg7 yg7Var, int i, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                yg7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                yg7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
