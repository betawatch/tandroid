// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f1b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lhc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ f1b(byte b, lhc lhcVar, boolean[] zArr) {
        this.a = b;
        this.b = lhcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        lhc lhcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    lhcVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    lhcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    lhcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
