// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr3 b;

    public /* synthetic */ kr3(lr3 lr3Var, byte b) {
        this.a = b;
        this.b = lr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lr3 lr3Var = this.b;
        switch (b) {
            case 0:
                if (lr3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) lr3Var.getParent()).removeView(lr3Var);
                    break;
                }
                break;
            default:
                lr3Var.a();
                break;
        }
    }
}
