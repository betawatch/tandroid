// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fla b;

    public /* synthetic */ bka(fla flaVar, byte b) {
        this.a = b;
        this.b = flaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fla flaVar = this.b;
        switch (b) {
            case 0:
                flaVar.r2 = true;
                st4 st4Var = flaVar.p2;
                st4Var.r.setText("");
                pl.G3(st4Var.r);
                break;
            default:
                cl6 cl6Var = new cl6((byte) 24);
                if (!flaVar.d) {
                    cl6Var.run();
                    break;
                } else {
                    st4 st4Var2 = flaVar.p2;
                    if (st4Var2 != null) {
                        pl.v1(st4Var2.r);
                    }
                    pl.f3(cl6Var, 300L);
                    break;
                }
        }
    }
}
