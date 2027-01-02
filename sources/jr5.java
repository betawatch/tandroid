// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jr5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr5 b;
    public final /* synthetic */ p48 c;

    public /* synthetic */ jr5(lr5 lr5Var, p48 p48Var, byte b) {
        this.a = b;
        this.b = lr5Var;
        this.c = p48Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p48 p48Var = this.c;
        lr5 lr5Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new jr5(lr5Var, p48Var, (byte) 1));
                break;
            default:
                lr5Var.i = p48Var.a;
                break;
        }
    }
}
