// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s68 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l78 b;

    public /* synthetic */ s68(l78 l78Var, byte b) {
        this.a = b;
        this.b = l78Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        l78 l78Var = this.b;
        switch (b) {
            case 0:
                l78Var.s0(false);
                break;
            default:
                l78Var.s0(false);
                break;
        }
    }
}
