// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og8 b;

    public /* synthetic */ mg8(og8 og8Var, byte b) {
        this.a = b;
        this.b = og8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        og8 og8Var = this.b;
        switch (b) {
            case 0:
                og8Var.d.a(false);
                break;
            default:
                Runnable runnable = og8Var.L;
                og8Var.L = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = og8Var.M;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
