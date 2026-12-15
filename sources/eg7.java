// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class eg7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ eg7(lj7 lj7Var, int i, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                lj7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                lj7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
