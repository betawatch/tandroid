// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul8 b;

    public /* synthetic */ rl8(ul8 ul8Var, byte b) {
        this.a = b;
        this.b = ul8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ul8 ul8Var = this.b;
        switch (b) {
            case 0:
                ul8Var.a(true);
                break;
            default:
                ul8Var.d();
                break;
        }
    }
}
