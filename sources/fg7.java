// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fg7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ fg7(mj7 mj7Var, int i, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                mj7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                mj7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
