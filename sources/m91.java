// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ja1 b;

    public /* synthetic */ m91(ja1 ja1Var, byte b) {
        this.a = b;
        this.b = ja1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ja1 ja1Var = this.b;
        switch (b) {
            case 0:
                ja1Var.l0(false);
                break;
            default:
                ja1Var.c0();
                break;
        }
    }
}
