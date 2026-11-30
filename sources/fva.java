// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fva implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxa b;

    public /* synthetic */ fva(kxa kxaVar, byte b) {
        this.a = b;
        this.b = kxaVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                kxaVar.f2.setLoading(false);
                break;
            default:
                kxaVar.f2.setLoading(false);
                break;
        }
    }
}
