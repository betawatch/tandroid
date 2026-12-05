// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mwc implements uu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ twc b;

    public /* synthetic */ mwc(twc twcVar, byte b) {
        this.a = b;
        this.b = twcVar;
    }

    @Override // uu3
    public final void a(axa axaVar, float f, float f2) {
        byte b = this.a;
        twc twcVar = this.b;
        switch (b) {
            case 0:
                twcVar.C = f;
                twcVar.a.invalidate();
                break;
            case 1:
                twcVar.c0 = f;
                em1 em1Var = twcVar.a;
                em1Var.invalidate();
                if (em1Var.getParent() instanceof View) {
                    ((View) em1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                twcVar.a0 = f;
                em1 em1Var2 = twcVar.a;
                em1Var2.invalidate();
                if (em1Var2.getParent() instanceof View) {
                    ((View) em1Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
