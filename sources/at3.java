// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class at3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bt3 b;

    public /* synthetic */ at3(bt3 bt3Var, byte b) {
        this.a = b;
        this.b = bt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bt3 bt3Var = this.b;
        switch (b) {
            case 0:
                if (bt3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) bt3Var.getParent()).removeView(bt3Var);
                    break;
                }
                break;
            default:
                bt3Var.a();
                break;
        }
    }
}
