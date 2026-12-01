// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ shc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ fy0(shc shcVar, boolean[] zArr) {
        this.b = shcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    shcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    shcVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fy0(boolean[] zArr, shc shcVar) {
        this.c = zArr;
        this.b = shcVar;
    }
}
