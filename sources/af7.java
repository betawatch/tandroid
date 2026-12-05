// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class af7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lv2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ af7(lv2 lv2Var, int i, byte b) {
        this.a = b;
        this.b = lv2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        lv2 lv2Var = this.b;
        switch (b) {
            case 0:
                lv2Var.accept(Integer.valueOf(i));
                break;
            default:
                lv2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
