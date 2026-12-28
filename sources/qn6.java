// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ un6 b;

    public /* synthetic */ qn6(un6 un6Var, byte b) {
        this.a = b;
        this.b = un6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        un6 un6Var = this.b;
        switch (b) {
            case 0:
                un6Var.y0.finishFragment();
                break;
            case 1:
                un6Var.y0.finishFragment();
                break;
            case 2:
                un6Var.y0.finishFragment();
                break;
            default:
                un6Var.y0.finishFragment();
                break;
        }
    }
}
