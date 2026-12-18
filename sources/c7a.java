// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c7a implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r7a b;

    public /* synthetic */ c7a(r7a r7aVar, byte b) {
        this.a = b;
        this.b = r7aVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        r7a r7aVar = this.b;
        switch (b) {
            case 0:
                r7aVar.N0 = null;
                break;
            default:
                r7aVar.dismiss();
                break;
        }
    }
}
