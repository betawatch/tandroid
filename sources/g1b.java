// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g1b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ g1b(byte b, ohc ohcVar, boolean[] zArr) {
        this.a = b;
        this.b = ohcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        ohc ohcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    ohcVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    ohcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    ohcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
