// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z00 b;

    public /* synthetic */ q00(z00 z00Var, byte b) {
        this.a = b;
        this.b = z00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z00 z00Var = this.b;
        switch (b) {
            case 0:
                z00Var.onBackPressed();
                break;
            default:
                z00Var.W0();
                break;
        }
    }
}
