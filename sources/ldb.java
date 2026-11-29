// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ldb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ seb b;

    public /* synthetic */ ldb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.Y0.x(3, false);
                sebVar.r0 = null;
                break;
            default:
                heb hebVar = sebVar.Y0;
                if (hebVar != null) {
                    hebVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
