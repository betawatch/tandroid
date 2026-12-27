// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no1 implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;

    public /* synthetic */ no1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.Ec(false);
                break;
            default:
                rx1Var.Ec(false);
                break;
        }
    }
}
