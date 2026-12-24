// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p01 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ kyc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ p01(kyc kycVar, boolean[] zArr) {
        this.b = kycVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    kycVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    kycVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ p01(boolean[] zArr, kyc kycVar) {
        this.c = zArr;
        this.b = kycVar;
    }
}
