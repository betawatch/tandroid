// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k7a implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7a b;

    public /* synthetic */ k7a(z7a z7aVar, byte b) {
        this.a = b;
        this.b = z7aVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        z7a z7aVar = this.b;
        switch (b) {
            case 0:
                z7aVar.N0 = null;
                break;
            default:
                z7aVar.dismiss();
                break;
        }
    }
}
