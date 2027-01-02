// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class gm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im9 b;

    public /* synthetic */ gm9(im9 im9Var, byte b) {
        this.a = b;
        this.b = im9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        im9 im9Var = this.b;
        switch (b) {
            case 0:
                im9Var.g(false);
                break;
            default:
                jq7.f(im9Var.c).k(jq7.n5, new Object[0]);
                break;
        }
    }
}
