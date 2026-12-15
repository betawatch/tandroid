// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c6b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ smc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ c6b(byte b, smc smcVar, boolean[] zArr) {
        this.a = b;
        this.b = smcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        smc smcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    smcVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    smcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    smcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
