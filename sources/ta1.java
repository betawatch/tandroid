// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta1 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ta1(nb1 nb1Var, int i, byte b) {
        this.a = b;
        this.b = nb1Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        nb1 nb1Var = this.b;
        switch (b) {
            case 0:
                nb1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                nb1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
