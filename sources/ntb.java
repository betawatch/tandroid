// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ntb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uub b;

    public /* synthetic */ ntb(uub uubVar, byte b) {
        this.a = b;
        this.b = uubVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                uubVar.b1.x(3, false);
                uubVar.u0 = null;
                break;
            default:
                jub jubVar = uubVar.b1;
                if (jubVar != null) {
                    jubVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
