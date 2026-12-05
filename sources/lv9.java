// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ lv9(yv9 yv9Var, Exception exc, byte b) {
        this.a = b;
        this.b = yv9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                yv9Var.h(exc);
                break;
            case 1:
                yv9Var.h(exc);
                break;
            case 2:
                yv9Var.h(exc);
                break;
            default:
                yv9Var.h(exc);
                break;
        }
    }
}
