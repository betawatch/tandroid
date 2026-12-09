// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r4b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zkc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ r4b(byte b, zkc zkcVar, boolean[] zArr) {
        this.a = b;
        this.b = zkcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        zkc zkcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    zkcVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    zkcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zkcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
