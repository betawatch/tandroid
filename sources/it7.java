// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class it7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rt7 b;

    public /* synthetic */ it7(rt7 rt7Var, byte b) {
        this.a = b;
        this.b = rt7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rt7 rt7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                rt7Var.c();
                break;
            case 1:
                rt7Var.getClass();
                rt7Var.i = new it7(rt7Var, (byte) 2);
                break;
            default:
                rt7Var.o();
                break;
        }
    }
}
