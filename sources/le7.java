// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class le7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ le7(qh7 qh7Var, int i, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                qh7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                qh7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
