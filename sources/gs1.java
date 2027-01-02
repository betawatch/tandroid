// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gs1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs1 b;

    public /* synthetic */ gs1(hs1 hs1Var, byte b) {
        this.a = b;
        this.b = hs1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hs1 hs1Var = this.b;
        switch (b) {
            case 0:
                pr1 pr1Var = hs1Var.L.e0;
                if (pr1Var != null) {
                    pr1Var.X0 = false;
                    ay1 ay1Var = pr1Var.Y0;
                    if (ay1Var != null) {
                        ay1Var.s(false);
                        break;
                    }
                }
                break;
            default:
                pr1 pr1Var2 = hs1Var.L.e0;
                if (pr1Var2 != null) {
                    pr1Var2.v1();
                    break;
                }
                break;
        }
    }
}
