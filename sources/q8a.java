// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q8a implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f9a b;

    public /* synthetic */ q8a(f9a f9aVar, byte b) {
        this.a = b;
        this.b = f9aVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        f9a f9aVar = this.b;
        switch (b) {
            case 0:
                f9aVar.N0 = null;
                break;
            default:
                f9aVar.dismiss();
                break;
        }
    }
}
