// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
