// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uya implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zec b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ uya(byte b, zec zecVar, boolean[] zArr) {
        this.a = b;
        this.b = zecVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        zec zecVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    zecVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    zecVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    zecVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
