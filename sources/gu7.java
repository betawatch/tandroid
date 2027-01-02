// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu7 b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ gu7(iu7 iu7Var, Throwable th, byte b) {
        this.a = b;
        this.b = iu7Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        iu7 iu7Var = this.b;
        switch (b) {
            case 0:
                iu7Var.e = "failed: " + th.getMessage();
                break;
            default:
                iu7Var.e = "benchmark failed: " + th.getMessage();
                break;
        }
    }
}
