// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz9 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c0a b;

    public /* synthetic */ nz9(c0a c0aVar, byte b) {
        this.a = b;
        this.b = c0aVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        c0a c0aVar = this.b;
        switch (b) {
            case 0:
                c0aVar.K0 = null;
                break;
            default:
                c0aVar.dismiss();
                break;
        }
    }
}
