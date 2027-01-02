// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class as3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cs3 b;
    public final /* synthetic */ ds3 c;

    public /* synthetic */ as3(cs3 cs3Var, ds3 ds3Var, byte b) {
        this.a = b;
        this.b = cs3Var;
        this.c = ds3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ds3 ds3Var = this.c;
        cs3 cs3Var = this.b;
        switch (b) {
            case 0:
                ds3Var.J(cs3Var.a, cs3Var.b);
                break;
            default:
                ds3Var.y(cs3Var.a, cs3Var.b);
                break;
        }
    }
}
