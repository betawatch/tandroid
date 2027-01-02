// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ll1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pl1 b;

    public /* synthetic */ ll1(pl1 pl1Var, byte b) {
        this.a = b;
        this.b = pl1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pl1 pl1Var = this.b;
        switch (b) {
            case 0:
                ml1 ml1Var = pl1Var.o0;
                if (ml1Var != null) {
                    ml1Var.X(pl1Var);
                    break;
                }
                break;
            default:
                pl1Var.requestLayout();
                break;
        }
    }
}
