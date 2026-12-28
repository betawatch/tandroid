// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ha1 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ha1(za1 za1Var, int i, byte b) {
        this.a = b;
        this.b = za1Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        za1 za1Var = this.b;
        switch (b) {
            case 0:
                za1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                za1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
