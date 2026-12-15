// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class hg7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ hg7(oj7 oj7Var, int i, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                oj7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                oj7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
