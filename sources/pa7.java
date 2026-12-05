// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb7 b;

    public /* synthetic */ pa7(eb7 eb7Var, byte b) {
        this.a = b;
        this.b = eb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        eb7 eb7Var = this.b;
        switch (b) {
            case 0:
                eb7Var.l();
                break;
            case 1:
                eb7Var.getClass();
                rwa.f(false);
                rwa rwaVar = eb7Var.i0;
                if (rwaVar != null) {
                    rwaVar.b(eb7Var.F);
                }
                pl.e3(new pa7(eb7Var, b2));
                break;
            case 2:
                rwa.f(false);
                rwa rwaVar2 = eb7Var.i0;
                if (rwaVar2 != null) {
                    rwaVar2.b(eb7Var.F);
                }
                pl.e3(new pa7(eb7Var, (byte) 3));
                break;
            default:
                eb7Var.k();
                break;
        }
    }
}
