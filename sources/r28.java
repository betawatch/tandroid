// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r28 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j38 b;

    public /* synthetic */ r28(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                j38Var.A0(false);
                break;
            default:
                j38Var.A0(false);
                break;
        }
    }
}
