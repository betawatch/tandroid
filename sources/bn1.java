// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn1 implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;

    public /* synthetic */ bn1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.rc(false);
                break;
            default:
                hw1Var.rc(false);
                break;
        }
    }
}
