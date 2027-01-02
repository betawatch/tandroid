// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv8 b;

    public /* synthetic */ kv8(uv8 uv8Var, byte b) {
        this.a = b;
        this.b = uv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uv8 uv8Var = this.b;
        switch (b) {
            case 0:
                uv8Var.c();
                break;
            case 1:
                uv8Var.d();
                break;
            case 2:
                uv8Var.g(false);
                break;
            default:
                uv8Var.e();
                break;
        }
    }
}
