// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on6 b;

    public /* synthetic */ jn6(on6 on6Var, byte b) {
        this.a = b;
        this.b = on6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        on6 on6Var = this.b;
        switch (b) {
            case 0:
                on6Var.v0.finishFragment();
                break;
            default:
                on6Var.v0.finishFragment();
                break;
        }
    }
}
