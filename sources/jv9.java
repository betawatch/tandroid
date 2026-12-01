// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv9 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv9 b;

    public /* synthetic */ jv9(yv9 yv9Var, byte b) {
        this.a = b;
        this.b = yv9Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                yv9Var.K0 = null;
                break;
            default:
                yv9Var.dismiss();
                break;
        }
    }
}
