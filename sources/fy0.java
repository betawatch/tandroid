// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ vhc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ fy0(vhc vhcVar, boolean[] zArr) {
        this.b = vhcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    vhcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    vhcVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fy0(boolean[] zArr, vhc vhcVar) {
        this.c = zArr;
        this.b = vhcVar;
    }
}
