// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class o01 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ cxc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ o01(cxc cxcVar, boolean[] zArr) {
        this.b = cxcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        cxc cxcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    cxcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    cxcVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ o01(boolean[] zArr, cxc cxcVar) {
        this.c = zArr;
        this.b = cxcVar;
    }
}
