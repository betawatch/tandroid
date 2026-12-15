// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ca1 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wa1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ca1(wa1 wa1Var, int i, byte b) {
        this.a = b;
        this.b = wa1Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        wa1 wa1Var = this.b;
        switch (b) {
            case 0:
                wa1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                wa1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
