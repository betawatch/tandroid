// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mb1 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gc1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ mb1(gc1 gc1Var, int i, byte b) {
        this.a = b;
        this.b = gc1Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        gc1 gc1Var = this.b;
        switch (b) {
            case 0:
                gc1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                gc1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
