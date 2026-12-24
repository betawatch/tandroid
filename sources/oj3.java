// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ oj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.Y3();
                break;
            case 1:
                if (om3Var.Y3 != null) {
                    om3Var.getMessagesController().y4(0L, om3Var.Y3);
                    om3Var.Y3 = null;
                    om3Var.h5();
                    break;
                }
                break;
            case 2:
                om3Var.A3(true);
                break;
            default:
                om3Var.A3(true);
                break;
        }
    }
}
