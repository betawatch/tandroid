// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr7 b;
    public final /* synthetic */ mr7 c;

    public /* synthetic */ uq7(lr7 lr7Var, mr7 mr7Var, byte b) {
        this.a = b;
        this.b = lr7Var;
        this.c = mr7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mr7 mr7Var = this.c;
        lr7 lr7Var = this.b;
        switch (b) {
            case 0:
                lr7Var.w0(mr7Var.g);
                break;
            case 1:
                lr7Var.w0(mr7Var.h);
                break;
            case 2:
                lr7Var.w0(mr7Var.d);
                break;
            default:
                lr7Var.getClass();
                if (!mr7Var.j) {
                    mr7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        gr7 gr7Var = lr7Var.b[i].g;
                        if (gr7Var != null) {
                            gr7Var.g3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
