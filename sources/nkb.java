// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nkb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ulb b;

    public /* synthetic */ nkb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                ulbVar.Y0.x(3, false);
                ulbVar.r0 = null;
                break;
            default:
                jlb jlbVar = ulbVar.Y0;
                if (jlbVar != null) {
                    jlbVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
