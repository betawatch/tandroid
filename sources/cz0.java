// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xmc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ cz0(xmc xmcVar, boolean[] zArr) {
        this.b = xmcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        xmc xmcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    xmcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    xmcVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cz0(boolean[] zArr, xmc xmcVar) {
        this.c = zArr;
        this.b = xmcVar;
    }
}
