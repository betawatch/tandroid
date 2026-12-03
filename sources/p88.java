// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class p88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a98 b;

    public /* synthetic */ p88(a98 a98Var, byte b) {
        this.a = b;
        this.b = a98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a98 a98Var = this.b;
        switch (b) {
            case 0:
                if (a98Var.H) {
                    a98Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                a98Var.h();
                break;
            default:
                int i = a98.r0;
                a98Var.h();
                break;
        }
    }
}
