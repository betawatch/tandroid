// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bza implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kfc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ bza(byte b, kfc kfcVar, boolean[] zArr) {
        this.a = b;
        this.b = kfcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        kfc kfcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    kfcVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    kfcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    kfcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
