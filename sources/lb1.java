// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lb1 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ lb1(fc1 fc1Var, int i, byte b) {
        this.a = b;
        this.b = fc1Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        fc1 fc1Var = this.b;
        switch (b) {
            case 0:
                fc1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                fc1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
