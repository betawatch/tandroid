// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hx9 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx9 b;

    public /* synthetic */ hx9(wx9 wx9Var, byte b) {
        this.a = b;
        this.b = wx9Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        wx9 wx9Var = this.b;
        switch (b) {
            case 0:
                wx9Var.K0 = null;
                break;
            default:
                wx9Var.dismiss();
                break;
        }
    }
}
