// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
