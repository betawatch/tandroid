// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class skb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zlb b;

    public /* synthetic */ skb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                zlbVar.Y0.x(3, false);
                zlbVar.r0 = null;
                break;
            default:
                olb olbVar = zlbVar.Y0;
                if (olbVar != null) {
                    olbVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
