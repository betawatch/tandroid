// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ef7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ef7(li7 li7Var, int i, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                li7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                li7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
