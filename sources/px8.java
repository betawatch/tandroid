// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class px8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx8 b;

    public /* synthetic */ px8(vx8 vx8Var, byte b) {
        this.a = b;
        this.b = vx8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vx8 vx8Var = this.b;
        switch (b) {
            case 0:
                vx8Var.h0 = true;
                break;
            case 1:
                vx8Var.w();
                break;
            default:
                if (!vx8Var.n0) {
                    gv6 gv6Var = vx8Var.M;
                    gv6Var.getClass();
                    gv6Var.n(vx8Var);
                    break;
                }
                break;
        }
    }
}
