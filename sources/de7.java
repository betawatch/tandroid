// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class de7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ de7(kh7 kh7Var, int i, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                kh7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                kh7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
