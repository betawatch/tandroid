// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ad7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ad7(fg7 fg7Var, int i, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                fg7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                fg7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
