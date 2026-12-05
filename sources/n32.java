// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n32 implements tu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // tu3
    public final void a(axa axaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                q32 q32Var = (q32) obj;
                q32Var.w = null;
                if (!z) {
                    q32Var.f = f3;
                    q32Var.c();
                    break;
                } else {
                    q32Var.h = f3;
                    break;
                }
            case 1:
                vx9 vx9Var = (vx9) obj;
                wx9 wx9Var = vx9Var.P;
                if (wx9Var.l0 == axaVar) {
                    wx9Var.l0 = null;
                    if (!z) {
                        vx9Var.k(f3);
                        break;
                    }
                }
                break;
            default:
                bjb bjbVar = (bjb) obj;
                if (!z) {
                    bjbVar.N0.setTranslationY(f3);
                    bjbVar.N0.L = false;
                    bjbVar.p2 = null;
                    bjbVar.q2 = null;
                    break;
                }
                break;
        }
    }
}
