// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sxa implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;

    public /* synthetic */ sxa(xza xzaVar, byte b) {
        this.a = b;
        this.b = xzaVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                xzaVar.b2.setLoading(false);
                break;
            default:
                xzaVar.b2.setLoading(false);
                break;
        }
    }
}
