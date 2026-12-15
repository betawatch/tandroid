// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rn6 b;

    public /* synthetic */ mn6(rn6 rn6Var, byte b) {
        this.a = b;
        this.b = rn6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        rn6 rn6Var = this.b;
        switch (b) {
            case 0:
                rn6Var.v0.finishFragment();
                break;
            default:
                rn6Var.v0.finishFragment();
                break;
        }
    }
}
