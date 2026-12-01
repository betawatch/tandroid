// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
