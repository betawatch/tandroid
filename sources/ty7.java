// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ty7 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mz7 b;

    public /* synthetic */ ty7(mz7 mz7Var, byte b) {
        this.a = b;
        this.b = mz7Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        mz7 mz7Var = this.b;
        switch (b) {
            case 0:
                mz7Var.y0(false);
                break;
            default:
                mz7Var.y0(false);
                break;
        }
    }
}
