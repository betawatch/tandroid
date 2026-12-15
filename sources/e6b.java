// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e6b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vmc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ e6b(byte b, vmc vmcVar, boolean[] zArr) {
        this.a = b;
        this.b = vmcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        vmc vmcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    vmcVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    vmcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    vmcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
