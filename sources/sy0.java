// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ fkc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ sy0(fkc fkcVar, boolean[] zArr) {
        this.b = fkcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    fkcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    fkcVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ sy0(boolean[] zArr, fkc fkcVar) {
        this.c = zArr;
        this.b = fkcVar;
    }
}
