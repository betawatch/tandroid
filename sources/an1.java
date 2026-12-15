// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an1 implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ an1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.oc(false);
                break;
            default:
                gw1Var.oc(false);
                break;
        }
    }
}
