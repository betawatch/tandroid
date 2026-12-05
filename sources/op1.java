// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz b;

    public /* synthetic */ op1(pz pzVar, byte b) {
        this.a = b;
        this.b = pzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pz pzVar = this.b;
        switch (b) {
            case 0:
                pl.G3(pzVar);
                break;
            default:
                kn8 kn8Var = (kn8) pzVar.g2;
                ld2 ld2Var = kn8Var.n;
                if (ld2Var != null && ld2Var.getDelegate() != null) {
                    kn8Var.n.getDelegate().m1(kn8Var.n, false);
                    break;
                }
                break;
        }
    }
}
