// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fa1 b;

    public /* synthetic */ m91(fa1 fa1Var, byte b) {
        this.a = b;
        this.b = fa1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fa1 fa1Var = this.b;
        switch (b) {
            case 0:
                fa1Var.t0(false);
                break;
            default:
                fa1Var.i0();
                break;
        }
    }
}
