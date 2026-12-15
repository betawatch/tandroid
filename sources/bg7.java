// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class bg7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ bg7(ij7 ij7Var, int i, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                ij7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ij7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
