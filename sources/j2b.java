// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j2b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4b b;

    public /* synthetic */ j2b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                t4bVar.b2.setLoading(false);
                break;
            default:
                t4bVar.b2.setLoading(false);
                break;
        }
    }
}
