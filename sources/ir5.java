// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr5 b;

    public /* synthetic */ ir5(lr5 lr5Var, byte b) {
        this.a = b;
        this.b = lr5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lr5 lr5Var = this.b;
        switch (b) {
            case 0:
                x11 x11Var = lr5Var.A;
                if (x11Var != null) {
                    lr5Var.a.g(x11Var);
                    lr5Var.A = null;
                    break;
                }
                break;
            default:
                lr5Var.a(null, true, null);
                break;
        }
    }
}
