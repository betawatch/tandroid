// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class owc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ twc b;

    public /* synthetic */ owc(twc twcVar, byte b) {
        this.a = b;
        this.b = twcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        twc twcVar = this.b;
        switch (b) {
            case 0:
                em1 em1Var = twcVar.a;
                if (em1Var.getParent() instanceof View) {
                    ((View) em1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                twcVar.p();
                break;
        }
    }
}
