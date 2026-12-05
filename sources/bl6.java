// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bl6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gl6 b;

    public /* synthetic */ bl6(gl6 gl6Var, byte b) {
        this.a = b;
        this.b = gl6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        gl6 gl6Var = this.b;
        switch (b) {
            case 0:
                gl6Var.v0.finishFragment();
                break;
            default:
                gl6Var.v0.finishFragment();
                break;
        }
    }
}
