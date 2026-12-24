// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sb1 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ sb1(mc1 mc1Var, int i, byte b) {
        this.a = b;
        this.b = mc1Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        mc1 mc1Var = this.b;
        switch (b) {
            case 0:
                mc1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                mc1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
