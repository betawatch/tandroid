// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class st3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tt3 b;

    public /* synthetic */ st3(tt3 tt3Var, byte b) {
        this.a = b;
        this.b = tt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tt3 tt3Var = this.b;
        switch (b) {
            case 0:
                if (tt3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) tt3Var.getParent()).removeView(tt3Var);
                    break;
                }
                break;
            default:
                tt3Var.a();
                break;
        }
    }
}
