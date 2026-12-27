// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vw3 b;

    public /* synthetic */ uw3(vw3 vw3Var, byte b) {
        this.a = b;
        this.b = vw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vw3 vw3Var = this.b;
        switch (b) {
            case 0:
                if (vw3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) vw3Var.getParent()).removeView(vw3Var);
                    break;
                }
                break;
            default:
                vw3Var.a();
                break;
        }
    }
}
