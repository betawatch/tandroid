// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb1 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qb1(kc1 kc1Var, int i, byte b) {
        this.a = b;
        this.b = kc1Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        kc1 kc1Var = this.b;
        switch (b) {
            case 0:
                kc1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                kc1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
