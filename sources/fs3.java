// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gs3 b;

    public /* synthetic */ fs3(gs3 gs3Var, byte b) {
        this.a = b;
        this.b = gs3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gs3 gs3Var = this.b;
        switch (b) {
            case 0:
                if (gs3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) gs3Var.getParent()).removeView(gs3Var);
                    break;
                }
                break;
            default:
                gs3Var.a();
                break;
        }
    }
}
