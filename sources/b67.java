// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c67 b;

    public /* synthetic */ b67(c67 c67Var, byte b) {
        this.a = b;
        this.b = c67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c67 c67Var = this.b;
        switch (b) {
            case 0:
                if (c67Var.W != -1) {
                    jq7.f(c67Var.Y.g0.x).j(c67Var.W);
                    c67Var.W = -1;
                    break;
                }
                break;
            case 1:
                c67Var.Y.i();
                break;
            default:
                if (c67Var.W != -1) {
                    jq7.f(c67Var.Y.g0.x).j(c67Var.W);
                    c67Var.W = -1;
                    break;
                }
                break;
        }
    }
}
