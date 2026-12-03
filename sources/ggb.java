// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ggb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nhb b;

    public /* synthetic */ ggb(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                nhbVar.Y0.x(3, false);
                nhbVar.r0 = null;
                break;
            default:
                chb chbVar = nhbVar.Y0;
                if (chbVar != null) {
                    chbVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
