// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ok3 b;

    public /* synthetic */ hk3(ok3 ok3Var, byte b) {
        this.a = b;
        this.b = ok3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ok3 ok3Var = this.b;
        switch (b) {
            case 0:
                ok3Var.V.e5(false);
                break;
            default:
                ok3Var.K();
                break;
        }
    }
}
