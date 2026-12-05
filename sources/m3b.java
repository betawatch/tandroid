// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m3b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ m3b(byte b, yjc yjcVar, boolean[] zArr) {
        this.a = b;
        this.b = yjcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        yjc yjcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    yjcVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    yjcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    yjcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
