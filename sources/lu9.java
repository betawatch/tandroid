// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ou9 b;

    public /* synthetic */ lu9(ou9 ou9Var, byte b) {
        this.a = b;
        this.b = ou9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ou9 ou9Var = this.b;
        switch (b) {
            case 0:
                if (ou9Var.W != 0) {
                    ou9Var.V = true;
                    break;
                }
                break;
            default:
                ou9Var.c();
                break;
        }
    }
}
