// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ cnc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ cz0(cnc cncVar, boolean[] zArr) {
        this.b = cncVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    cncVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    cncVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cz0(boolean[] zArr, cnc cncVar) {
        this.c = zArr;
        this.b = cncVar;
    }
}
