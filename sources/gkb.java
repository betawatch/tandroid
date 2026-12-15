// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gkb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nlb b;

    public /* synthetic */ gkb(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                nlbVar.Y0.x(3, false);
                nlbVar.r0 = null;
                break;
            default:
                clb clbVar = nlbVar.Y0;
                if (clbVar != null) {
                    clbVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
