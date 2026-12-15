// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz9 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d0a b;

    public /* synthetic */ oz9(d0a d0aVar, byte b) {
        this.a = b;
        this.b = d0aVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        d0a d0aVar = this.b;
        switch (b) {
            case 0:
                d0aVar.K0 = null;
                break;
            default:
                d0aVar.dismiss();
                break;
        }
    }
}
