// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class st9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm8 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ st9(wm8 wm8Var, Exception exc, byte b) {
        this.a = b;
        this.b = wm8Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        wm8 wm8Var = this.b;
        switch (b) {
            case 0:
                ((cu9) wm8Var.b).h(exc);
                break;
            default:
                cu9 cu9Var = (cu9) wm8Var.b;
                cu9Var.m.a("recording segment interrupted in state=".concat(mm9.A(cu9Var.b0)), exc);
                int i = cu9Var.b0;
                if (i != 3) {
                    if (i == 2) {
                        cu9Var.E = true;
                        break;
                    }
                } else {
                    cu9Var.q();
                    break;
                }
                break;
        }
    }
}
