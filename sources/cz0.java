// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ zmc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ cz0(zmc zmcVar, boolean[] zArr) {
        this.b = zmcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        zmc zmcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    zmcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zmcVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cz0(boolean[] zArr, zmc zmcVar) {
        this.c = zArr;
        this.b = zmcVar;
    }
}
