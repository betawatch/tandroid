// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ kq7(lr7 lr7Var, int i, byte b) {
        this.a = b;
        this.b = lr7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gr7 gr7Var;
        byte b = this.a;
        int i = this.c;
        lr7 lr7Var = this.b;
        switch (b) {
            case 0:
                lr7Var.R1(i);
                break;
            case 1:
                if (!lr7Var.h && (gr7Var = lr7Var.b[i].g) != null) {
                    gr7Var.post(new kq7(lr7Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                lr7Var.v1(i);
                break;
            case 3:
                lr7Var.x1(i);
                lr7Var.v1(i);
                lr7Var.R1(i);
                break;
            default:
                lr7Var.x1(i);
                lr7Var.v1(i);
                lr7Var.Z1();
                lr7Var.W1(i, false);
                break;
        }
    }
}
