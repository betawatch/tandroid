// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ qic b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ sy0(qic qicVar, boolean[] zArr) {
        this.b = qicVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        qic qicVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    qicVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    qicVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ sy0(boolean[] zArr, qic qicVar) {
        this.c = zArr;
        this.b = qicVar;
    }
}
