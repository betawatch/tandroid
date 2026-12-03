// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ry0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ pic b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ry0(pic picVar, boolean[] zArr) {
        this.b = picVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        pic picVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    picVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    picVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ry0(boolean[] zArr, pic picVar) {
        this.c = zArr;
        this.b = picVar;
    }
}
