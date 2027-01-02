// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class hz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yz6 b;

    public /* synthetic */ hz6(yz6 yz6Var, byte b) {
        this.a = b;
        this.b = yz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yz6 yz6Var = this.b;
        switch (b) {
            case 0:
                yz6Var.m0(new hz6(yz6Var, (byte) 1));
                break;
            default:
                yz6Var.p0();
                break;
        }
    }
}
