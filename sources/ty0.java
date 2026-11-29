// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ rfc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ty0(rfc rfcVar, boolean[] zArr) {
        this.b = rfcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        rfc rfcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    rfcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    rfcVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ty0(boolean[] zArr, rfc rfcVar) {
        this.c = zArr;
        this.b = rfcVar;
    }
}
