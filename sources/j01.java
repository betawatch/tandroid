// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j01 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ege b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ j01(ege egeVar, boolean[] zArr) {
        this.b = egeVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        ege egeVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    egeVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    egeVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ j01(boolean[] zArr, ege egeVar) {
        this.c = zArr;
        this.b = egeVar;
    }
}
