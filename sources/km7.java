// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class km7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ km7(wp7 wp7Var, int i, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                wp7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                wp7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
