// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ih7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ih7(pk7 pk7Var, int i, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                pk7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                pk7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
